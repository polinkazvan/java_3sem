package org.example;

import java.util.Arrays;

public class Task131 {

    @FunctionalInterface
    public interface IntComparator {
        int compare(int a, int b);
    }
    public static final IntComparator DESCENDING = (a, b) -> Integer.compare(b, a);

    public static int[] sort(int[] array, IntComparator comparator) {
        int[] result = Arrays.copyOf(array, array.length);
        for (int i = 1; i < result.length; i++) {
            int current = result[i];
            int j = i - 1;
            while (j >= 0 && comparator.compare(result[j], current) > 0) {
                result[j + 1] = result[j];
                j--;
            }
            result[j + 1] = current;
        }
        return result;
    }
}