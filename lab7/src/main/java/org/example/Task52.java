package org.example;

import java.util.function.LongPredicate;
import java.util.stream.Stream;

public class Task52 {

    public static final LongPredicate IS_FIBONACCI = n ->
            n >= 0 && Stream.iterate(new long[]{0, 1}, pair -> new long[]{pair[1], pair[0] + pair[1]})
                    .map(pair -> pair[0])
                    .takeWhile(value -> value >= 0 && value <= n)
                    .anyMatch(value -> value == n);
}