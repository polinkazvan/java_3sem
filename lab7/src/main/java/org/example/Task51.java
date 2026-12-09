package org.example;

public class Task51 {

    @FunctionalInterface
    public interface FibonacciChecker {
        boolean isFibonacci(long n);
    }
    public static final FibonacciChecker CHECKER = n -> {
        if (n < 0) {
            return false;
        }
        long a = 0;
        long b = 1;
        while (a >= 0 && a < n) {
            long next = a + b;
            a = b;
            b = next;
        }
        return a == n;
    };
}