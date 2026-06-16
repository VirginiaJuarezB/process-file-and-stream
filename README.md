# block1-process-file-and-stream

## Description
This project demonstrates how to process data from a CSV file using Java Streams and functional programming techniques. It reads a file containing person information (name, town, age), parses it into `Person` objects, and performs various filtering and search operations while handling invalid line formats.

Key features:
- File reading using `Files.lines`.
- Data parsing and validation with custom exceptions.
- Filtering people by age and name using Java Streams.
- Searching for specific criteria (e.g., first person in a city).

## Technologies
- Java 17
- Maven

## Requirements
- JDK 17 or higher
- Maven 3.6+

## How to Run
1. Navigate to the project directory.
2. Compile the project:
   ```bash
   mvn compile
   ```
3. Run the application providing the path to a CSV file as an argument:
   ```bash
   mvn exec:java -Dexec.mainClass="ejercicio1.App" -Dexec.args="path/to/your/file.csv"
   ```
   *Note: The CSV file should use `:` as a delimiter (e.g., `Name:Town:Age`).*
