package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NumberCalculatorTest {

    @Test
    void calculatesSum() throws InvalidNumberException {
        assertEquals(6.0, NumberCalculator.sum(List.of(1.5, 2.5, 2.0)), 1e-9);
    }

    @Test
    void calculatesAverage() throws InvalidNumberException {
        assertEquals(2.0, NumberCalculator.average(List.of(1.5, 2.5, 2.0)), 1e-9);
    }

    @Test
    void throwsWhenListIsEmpty() {
        assertThrows(InvalidNumberException.class, () -> NumberCalculator.sum(List.of()));
    }

    @Test
    void throwsWhenSumIsOutOfRange() {
        List<Double> numbers = List.of(Double.MAX_VALUE, Double.MAX_VALUE);
        assertThrows(InvalidNumberException.class, () -> NumberCalculator.sum(numbers));
    }
}