package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LineParserTest {

    private final LineParser parser = new LineParser();

    @Test
    void parsesUsNumber() throws InvalidNumberException {
        assertEquals(1234.56, parser.parseLine("en-US;1,234.56", 1), 1e-9);
    }

    @Test
    void parsesGermanNumber() throws InvalidNumberException {
        assertEquals(1234.56, parser.parseLine("de-DE;1.234,56", 1), 1e-9);
    }

    @Test
    void parsesRussianNumber() throws InvalidNumberException {
        assertEquals(3.5, parser.parseLine("ru-RU;3,5", 1), 1e-9);
    }

    @Test
    void parsesNegativeNumber() throws InvalidNumberException {
        assertEquals(-10.25, parser.parseLine("en-US;-10.25", 1), 1e-9);
    }

    @Test
    void throwsOnEmptyLine() {
        InvalidNumberException e = assertThrows(InvalidNumberException.class,
                () -> parser.parseLine("", 6));
        assertEquals(6, e.getLineNumber());
    }

    @Test
    void throwsOnInvalidFormat() {
        assertThrows(InvalidNumberException.class, () -> parser.parseLine("12.5", 1));
    }

    @Test
    void throwsOnMissingNumber() {
        assertThrows(InvalidNumberException.class, () -> parser.parseLine("en-US;", 1));
    }

    @Test
    void throwsOnMissingLocale() {
        assertThrows(InvalidNumberException.class, () -> parser.parseLine(";5", 1));
    }

    @Test
    void throwsOnUnknownLocale() {
        assertThrows(InvalidNumberException.class, () -> parser.parseLine("zz-ZZ;5", 1));
    }

    @Test
    void throwsOnNotANumber() {
        assertThrows(InvalidNumberException.class, () -> parser.parseLine("en-US;abc", 1));
    }

    @Test
    void throwsOnTextAfterNumber() {
        assertThrows(InvalidNumberException.class, () -> parser.parseLine("ru-RU;7,5abc", 1));
    }

    @Test
    void throwsOnNumberOutOfRange() {
        assertThrows(InvalidNumberException.class,
                () -> parser.parseLine("en-US;" + "9".repeat(400), 1));
    }
}