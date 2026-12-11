package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fileName = "numbers.txt";
        if (args.length > 0) {
            fileName = args[0];
        }

        LineParser parser = new LineParser();
        List<Double> numbers = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(Path.of(fileName))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                try {
                    double number = parser.parseLine(line, lineNumber);
                    numbers.add(number);
                } catch (InvalidNumberException e) {
                    System.out.println("Error. " + e.getMessage());
                }
            }

            double sum = NumberCalculator.sum(numbers);
            double average = NumberCalculator.average(numbers);

            System.out.println();
            System.out.println("Count of numbers: " + numbers.size());
            System.out.println("Numbers: " + numbers);
            System.out.printf("Sum: %.4f%n", sum);
            System.out.printf("Average: %.4f%n", average);

        } catch (NoSuchFileException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } catch (InvalidNumberException e) {
            System.out.println("Error. " + e.getMessage());
        } catch (OutOfMemoryError e) {
            System.out.println("Not enough memory to process the file");
        }
    }
}