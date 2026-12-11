package org.example;

import java.util.List;

public class NumberCalculator {

    public static double sum(List<Double> numbers) throws InvalidNumberException {
        if (numbers.isEmpty()) {
            throw new InvalidNumberException("The file contains no valid numbers");
        }

        double sum = 0;
        for (double number : numbers) {
            sum += number;
        }

        if (!Double.isFinite(sum)) {
            throw new InvalidNumberException("Sum is out of range");
        }
        return sum;
    }

    public static double average(List<Double> numbers) throws InvalidNumberException {
        return sum(numbers) / numbers.size();
    }
}