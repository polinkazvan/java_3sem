package org.example;

import java.util.Arrays;
import java.util.Comparator;

public class Task132 {

    public static final Comparator<Integer> DESCENDING = (a, b) -> Integer.compare(b, a);

    public static int[] sortDescending(int[] array) {
        return Arrays.stream(array)
                .boxed()
                .sorted(DESCENDING)
                .mapToInt(Integer::intValue)
                .toArray();
    }
}