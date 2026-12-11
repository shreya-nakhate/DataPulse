# DataPulse-
Intelligent Data Cleaning and Analytics Engine
# DataPulse – Intelligent Data Cleaning and Analytics Engine

## Overview

DataPulse is a Java-based console application that helps users
inspect, clean, and analyze CSV datasets.

It identifies missing values, detects duplicate records,
calculates numerical statistics, generates a data quality report,
and exports cleaned datasets.

## Features

- Import CSV datasets
- Preview the first five records
- Identify missing values in each column
- Detect duplicate records
- Remove duplicate records
- Calculate average, minimum, and maximum for numeric columns
- Generate a data quality report
- Export cleaned data into a new CSV file

## Technologies Used

- Java
- Object-Oriented Programming concepts
- Java Collections Framework
- File Handling
- Exception Handling
- CSV Processing

## Requirements

- Java JDK 11 or later
- Command Prompt / Terminal
- Any Java IDE (optional)

## Project Structure

DataPulse/
- DataPulse.java
- sample_data.csv
- README.md

## How to Run

### Step 1: Install Java

Install JDK 11 or later.

Check your Java installation:

    java -version
    javac -version

### Step 2: Open the Project Folder

Open Command Prompt or Terminal inside the DataPulse folder.

### Step 3: Compile the Program

    javac DataPulse.java

### Step 4: Run the Program

    java DataPulse

### Step 5: Load the Sample Dataset

Choose option 1 and enter:

    sample_data.csv

You can now use the menu to explore the dataset.

## Run with a Dataset Path

You can also provide the CSV filename when starting the program:

    java DataPulse sample_data.csv

## Example Workflow

1. Load sample_data.csv.
2. Preview the dataset.
3. Analyze missing values.
4. Detect duplicate records.
5. Remove duplicate records.
6. View numeric column statistics.
7. Generate the data quality report.
8. Export the cleaned dataset as cleaned_data.csv.

## Important Notes

- The application processes CSV files with one record per line.
- Quoted commas and escaped quotation marks are supported.
- Multiline quoted CSV fields are not supported.
- Duplicate removal keeps the first occurrence of each identical row.
- Numeric statistics ignore blank and non-numeric values.

## Author
Shreya Nakhate
