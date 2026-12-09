package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 5 Определить, является ли число элементом Фибоначчи с помощью лямбда-выражений.
        System.out.println(" TASK 5 ");
        long[] numbers = {0, 1, 4, 8, 20, 144};
        for (long n : numbers) {
            System.out.println(n + ": " + Task51.CHECKER.isFibonacci(n) + " / " + Task52.IS_FIBONACCI.test(n));
        }

        System.out.print("Enter number: ");
        long number = scanner.nextLong();
        System.out.println(Task51.CHECKER.isFibonacci(number));
        System.out.println(Task52.IS_FIBONACCI.test(number));

        // 13 Создать массив целых чисел. Используя лямбда-выражение,
        // отсортировать массив по убыванию.
        System.out.println(" TASK 13 ");
        int[] demo = {5, -3, 12, 0, 7, 7, -10, 42, 1};
        System.out.println("Source: " + Arrays.toString(demo));
        System.out.println(Arrays.toString(Task131.sort(demo, Task131.DESCENDING)));
        System.out.println(Arrays.toString(Task132.sortDescending(demo)));

        System.out.print("Enter array size: ");
        int size = scanner.nextInt();
        int[] array = new int[size];
        System.out.print("Enter elements: ");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        System.out.println(Arrays.toString(Task131.sort(array, Task131.DESCENDING)));
        System.out.println(Arrays.toString(Task132.sortDescending(array)));

        // 28 Дано время в 12-часовом формате в виде строки.
        // Конвертировать время в 24-часовой формат.
        System.out.println(" TASK 28 ");
        String[] times = {"12:00 AM", "7:45 AM", "12:30 PM", "07:45 PM", "11:59 pm"};
        for (String time : times) {
            System.out.println(time + " -> " + Task281.CONVERTER.convert(time) + " / " + Task282.CONVERTER.apply(time));
        }

        scanner.nextLine();
        System.out.print("Enter time (for example 7:45 PM): ");
        String time = scanner.nextLine();
        try {
            System.out.println(Task281.CONVERTER.convert(time));
            System.out.println(Task282.CONVERTER.apply(time));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid input: " + e.getMessage());
        }
    }
}