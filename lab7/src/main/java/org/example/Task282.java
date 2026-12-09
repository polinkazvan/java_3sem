package org.example;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import java.util.function.UnaryOperator;

public class Task282 {

    private static final DateTimeFormatter INPUT = new DateTimeFormatterBuilder()
            .parseCaseInsensitive()
            .appendPattern("h:mm a")
            .toFormatter(Locale.ENGLISH)
            .withResolverStyle(ResolverStyle.STRICT);

    private static final DateTimeFormatter OUTPUT = DateTimeFormatter.ofPattern("HH:mm");

    public static final UnaryOperator<String> CONVERTER = time12 -> {
        if (time12 == null) {
            throw new IllegalArgumentException("Time must not be null");
        }
        try {
            return LocalTime.parse(time12.trim(), INPUT).format(OUTPUT);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid time: " + time12, e);
        }
    };
}