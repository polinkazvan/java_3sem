package org.example;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class Lab7Test {

    @Test
    void task51() {
        assertTrue(Task51.CHECKER.isFibonacci(0));
        assertTrue(Task51.CHECKER.isFibonacci(13));
        assertFalse(Task51.CHECKER.isFibonacci(4));
        assertFalse(Task51.CHECKER.isFibonacci(-1));
        assertFalse(Task51.CHECKER.isFibonacci(Long.MAX_VALUE));
    }

    @Test
    void task52() {
        assertTrue(Task52.IS_FIBONACCI.test(0));
        assertTrue(Task52.IS_FIBONACCI.test(13));
        assertFalse(Task52.IS_FIBONACCI.test(4));
        assertFalse(Task52.IS_FIBONACCI.test(-1));
        assertFalse(Task52.IS_FIBONACCI.test(Long.MAX_VALUE));
    }

    @Test
    void task131() {
        int[] source = {5, -3, Integer.MIN_VALUE, 7, 7, Integer.MAX_VALUE};

        assertArrayEquals(new int[]{Integer.MAX_VALUE, 7, 7, 5, -3, Integer.MIN_VALUE},
                Task131.sort(source, Task131.DESCENDING));
        assertArrayEquals(new int[]{5, -3, Integer.MIN_VALUE, 7, 7, Integer.MAX_VALUE}, source);
    }

    @Test
    void task132() {
        int[] source = {5, -3, Integer.MIN_VALUE, 7, 7, Integer.MAX_VALUE};

        assertArrayEquals(new int[]{Integer.MAX_VALUE, 7, 7, 5, -3, Integer.MIN_VALUE},
                Task132.sortDescending(source));
        assertArrayEquals(new int[]{5, -3, Integer.MIN_VALUE, 7, 7, Integer.MAX_VALUE}, source);
    }

    @Test
    void task281() {
        assertEquals("00:00", Task281.CONVERTER.convert("12:00 AM"));
        assertEquals("07:45", Task281.CONVERTER.convert("7:45 AM"));
        assertEquals("12:00", Task281.CONVERTER.convert("12:00 PM"));
        assertEquals("19:45", Task281.CONVERTER.convert("7:45 pm"));

        assertThrows(IllegalArgumentException.class, () -> Task281.CONVERTER.convert(null));
        assertThrows(IllegalArgumentException.class, () -> Task281.CONVERTER.convert("abc"));
        assertThrows(IllegalArgumentException.class, () -> Task281.CONVERTER.convert("0:30 AM"));
        assertThrows(IllegalArgumentException.class, () -> Task281.CONVERTER.convert("13:00 PM"));
        assertThrows(IllegalArgumentException.class, () -> Task281.CONVERTER.convert("12:60 PM"));
    }

    @Test
    void task282() {
        assertEquals("00:00", Task282.CONVERTER.apply("12:00 AM"));
        assertEquals("07:45", Task282.CONVERTER.apply("7:45 AM"));
        assertEquals("12:00", Task282.CONVERTER.apply("12:00 PM"));
        assertEquals("19:45", Task282.CONVERTER.apply("7:45 pm"));

        assertThrows(IllegalArgumentException.class, () -> Task282.CONVERTER.apply(null));
        assertThrows(IllegalArgumentException.class, () -> Task282.CONVERTER.apply("abc"));
    }

    @Test
    void mainProgram() {
        assertTrue(runMain("8\n3\n1 3 2\n7:45 PM\n").contains("[3, 2, 1]"));
        assertTrue(runMain("8\n3\n1 3 2\nabc\n").contains("Invalid input"));
    }

    private static String runMain(String input) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes()));
            System.setOut(new PrintStream(output));
            Main.main(new String[]{});
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        return output.toString();
    }
}