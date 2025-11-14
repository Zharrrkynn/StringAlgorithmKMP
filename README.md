# KMP String Search — Java Implementation

This repository contains a from-scratch implementation of the Knuth–Morris–Pratt (KMP) string-matching algorithm in Java. The project includes source code, test cases using three different input sizes (short, medium, long), sample outputs, and a summary report analyzing the algorithm’s behavior and complexity.

## Project Structure
kmp-string-search/
  src/
    KMP.java
    Main.java
  samples/
    input_short.txt
    input_medium.txt
    input_long.txt
    output_short.txt
    output_medium.txt
    output_long.txt
  README.md
  report.md

## How to Compile and Run
1. Compile all Java files:
javac src/*.java -d out

2. Run the program:
java -cp out Main

## Description
This project implements the KMP algorithm. The implementation performs pattern searching on three text samples of different sizes:
- Short string
- Medium-length string
- Long string

The program outputs:
- Length of text and pattern
- Number of matches
- First match positions
- Execution time in ms

Sample input/output files are located in samples/.

## Included Analysis
See report.docx for full algorithm explanation and complexity analysis.
