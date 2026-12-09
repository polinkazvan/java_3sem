package org.example;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task281 {

    @FunctionalInterface
    public interface TimeConverter {
        String convert(String time12);
    }
    private static final Pattern TIME_12 = Pattern.compile("(\\d{1,2}):(\\d{2}) ([AaPp][Mm])");

    public static final TimeConverter CONVERTER = time12 -> {
        if (time12 == null) {
            throw new IllegalArgumentException("Time must not be null");
        }
        Matcher matcher = TIME_12.matcher(time12.trim());
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid time format: " + time12);
        }
        int hours = Integer.parseInt(matcher.group(1));
        int minutes = Integer.parseInt(matcher.group(2));
        String period = matcher.group(3).toUpperCase();

        if (hours < 1 || hours > 12 || minutes > 59) {
            throw new IllegalArgumentException("Invalid time value: " + time12);
        }

        if (period.equals("AM")) {
            if (hours == 12) {
                hours = 0;
            }
        } else {
            if (hours != 12) {
                hours += 12;
            }
        }
        return String.format("%02d:%02d", hours, minutes);
    };
}