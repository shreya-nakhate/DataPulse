import java.io.*;
import java.nio.file.*;
import java.util.*;

public class DataPulse {
    private static List<String> headers = new ArrayList<>();
    private static List<List<String>> data = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("       DATAPULSE ANALYTICS");
        System.out.println("  Data Cleaning & Analysis Engine");
        System.out.println("====================================");

        if (args.length > 0) {
            loadCSV(args[0]);
        }

        while (true) {
            System.out.println("\n----------- MAIN MENU -----------");
            System.out.println("1. Load CSV Dataset");
            System.out.println("2. Preview Dataset");
            System.out.println("3. Analyze Missing Values");
            System.out.println("4. Detect Duplicate Records");
            System.out.println("5. Remove Duplicate Records");
            System.out.println("6. Numeric Column Statistics");
            System.out.println("7. Generate Data Quality Report");
            System.out.println("8. Export Cleaned Dataset");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Enter CSV file path: ");
                    loadCSV(sc.nextLine().trim());
                    break;
                case "2": previewData(); break;
                case "3": analyzeMissingValues(); break;
                case "4": detectDuplicates(); break;
                case "5": removeDuplicates(); break;
                case "6": numericStatistics(); break;
                case "7": qualityReport(); break;
                case "8": exportCSV(); break;
                case "9":
                    System.out.println("Thank you for using DataPulse!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void loadCSV(String filePath) {
        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));
            if (lines.isEmpty()) {
                System.out.println("The CSV file is empty.");
                return;
            }

            List<String> newHeaders = parseCSVLine(lines.get(0));
            List<List<String>> newData = new ArrayList<>();

            for (int i = 1; i < lines.size(); i++) {
                if (lines.get(i).trim().isEmpty()) continue;

                List<String> row = parseCSVLine(lines.get(i));
                while (row.size() < newHeaders.size()) row.add("");

                if (row.size() > newHeaders.size()) {
                    System.out.println("Warning: Skipped malformed row " + (i + 1));
                    continue;
                }
                newData.add(row);
            }

            headers = newHeaders;
            data = newData;
            System.out.println("Dataset loaded successfully!");
            System.out.println("Columns: " + headers.size());
            System.out.println("Records: " + data.size());
        } catch (IOException e) {
            System.out.println("Unable to read file: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid CSV format: " + e.getMessage());
        }
    }

    private static List<String> parseCSVLine(String line) {
        List<String> values = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean insideQuotes = false;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);
            if (ch == '"') {
                if (insideQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    value.append('"');
                    i++;
                } else {
                    insideQuotes = !insideQuotes;
                }
            } else if (ch == ',' && !insideQuotes) {
                values.add(value.toString().trim());
                value.setLength(0);
            } else {
                value.append(ch);
            }
        }
        values.add(value.toString().trim());
        return values;
    }

    private static boolean isLoaded() {
        if (headers.isEmpty()) {
            System.out.println("Please load a CSV dataset first.");
            return false;
        }
        return true;
    }

    private static void previewData() {
        if (!isLoaded()) return;
        System.out.println("\nDATASET PREVIEW");
        System.out.println(String.join(" | ", headers));
        for (int i = 0; i < Math.min(5, data.size()); i++) {
            System.out.println(String.join(" | ", data.get(i)));
        }
        System.out.println("\nTotal records: " + data.size());
    }

    private static void analyzeMissingValues() {
        if (!isLoaded()) return;
        System.out.println("\nMISSING VALUE ANALYSIS");
        for (int col = 0; col < headers.size(); col++) {
            int missing = 0;
            for (List<String> row : data) {
                if (row.get(col).trim().isEmpty()) missing++;
            }
            System.out.println(headers.get(col) + ": " + missing + " missing values");
        }
    }

    private static int countDuplicates() {
        Set<List<String>> uniqueRows = new HashSet<>();
        int duplicates = 0;
        for (List<String> row : data) {
            if (!uniqueRows.add(row)) duplicates++;
        }
        return duplicates;
    }

    private static void detectDuplicates() {
        if (!isLoaded()) return;
        System.out.println("\nDuplicate records found: " + countDuplicates());
    }

    private static void removeDuplicates() {
        if (!isLoaded()) return;
        int before = data.size();
        data = new ArrayList<>(new LinkedHashSet<>(data));
        System.out.println("Duplicate records removed: " + (before - data.size()));
        System.out.println("Remaining records: " + data.size());
    }

    private static void numericStatistics() {
        if (!isLoaded()) return;
        System.out.println("\nNUMERIC COLUMN STATISTICS");

        for (int col = 0; col < headers.size(); col++) {
            List<Double> numbers = new ArrayList<>();
            for (List<String> row : data) {
                try {
                    String value = row.get(col).trim();
                    if (!value.isEmpty()) numbers.add(Double.parseDouble(value));
                } catch (NumberFormatException ignored) {
                    // Ignore non-numeric cells.
                }
            }

            if (numbers.isEmpty()) continue;
            double sum = 0, min = numbers.get(0), max = numbers.get(0);
            for (double number : numbers) {
                sum += number;
                min = Math.min(min, number);
                max = Math.max(max, number);
            }

            System.out.println("\nColumn: " + headers.get(col));
            System.out.printf("Average: %.2f%n", sum / numbers.size());
            System.out.printf("Minimum: %.2f%n", min);
            System.out.printf("Maximum: %.2f%n", max);
            System.out.println("Numeric values: " + numbers.size());
        }
    }

    private static void qualityReport() {
        if (!isLoaded()) return;
        int totalCells = data.size() * headers.size();
        int missingCells = 0;

        for (List<String> row : data) {
            for (String value : row) {
                if (value.trim().isEmpty()) missingCells++;
            }
        }

        double completeness = totalCells == 0 ? 100.0
                : (totalCells - missingCells) * 100.0 / totalCells;

        System.out.println("\n========== DATA QUALITY REPORT ==========");
        System.out.println("Total records: " + data.size());
        System.out.println("Total columns: " + headers.size());
        System.out.println("Total cells: " + totalCells);
        System.out.println("Missing cells: " + missingCells);
        System.out.println("Duplicate records: " + countDuplicates());
        System.out.printf("Data completeness: %.2f%%%n", completeness);
        System.out.println("=========================================");
    }

    private static void exportCSV() {
        if (!isLoaded()) return;
        System.out.print("Enter output filename (example: cleaned_data.csv): ");
        String fileName = sc.nextLine().trim();
        if (fileName.isEmpty()) {
            System.out.println("Filename cannot be empty.");
            return;
        }

        try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName))) {
            writer.write(writeCSVLine(headers));
            writer.newLine();
            for (List<String> row : data) {
                writer.write(writeCSVLine(row));
                writer.newLine();
            }
            System.out.println("Cleaned dataset exported to: " + fileName);
        } catch (IOException e) {
            System.out.println("Export failed: " + e.getMessage());
        }
    }

    private static String writeCSVLine(List<String> values) {
        List<String> escaped = new ArrayList<>();
        for (String value : values) {
            String safe = value.replace("\"", "\"\"");
            if (safe.contains(",") || safe.contains("\"") || safe.contains("\n")) {
                safe = "\"" + safe + "\"";
            }
            escaped.add(safe);
        }
        return String.join(",", escaped);
    }
}
