package org.example;

import java.text.NumberFormat;
import java.text.ParsePosition;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class LineParser {
    private static final List<Locale> AVAILABLE_LOCALES = Arrays.asList(Locale.getAvailableLocales());

    public double parseLine(String line, int lineNumber) throws InvalidNumberException {
        if (line.isBlank()) {
            throw new InvalidNumberException(lineNumber, "Empty line");
        }

        String[] parts = line.split(";", -1);
        if (parts.length != 2) {
            throw new InvalidNumberException(lineNumber, "Invalid record format (expected locale;number): " + line);
        }

        String localeTag = parts[0].trim();
        String numberText = parts[1].trim();

        if (localeTag.isEmpty()) {
            throw new InvalidNumberException(lineNumber, "Locale is missing");
        }
        if (numberText.isEmpty()) {
            throw new InvalidNumberException(lineNumber, "Number is missing");
        }

        Locale locale = Locale.forLanguageTag(localeTag);
        if (!AVAILABLE_LOCALES.contains(locale)) {
            throw new InvalidNumberException(lineNumber, "Unknown locale: " + localeTag);
        }

        return toDouble(numberText, locale, lineNumber);
    }

    private double toDouble(String numberText, Locale locale, int lineNumber) throws InvalidNumberException {
        NumberFormat format = NumberFormat.getInstance(locale);
        ParsePosition position = new ParsePosition(0);
        Number result = format.parse(numberText, position);

        if (result == null || position.getIndex() != numberText.length()) {
            throw new InvalidNumberException(lineNumber, "Not a number: " + numberText);
        }

        double value = result.doubleValue();
        if (!Double.isFinite(value)) {
            throw new InvalidNumberException(lineNumber, "Number is out of range");
        }
        return value;
    }
}