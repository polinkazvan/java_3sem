package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class Task13ATest {

    @Test
    void hasSameEndsChecksFirstAndLastLetter() {
        assertTrue(Task13A.hasSameEnds("level"));
        assertTrue(Task13A.hasSameEnds("aa"));
        assertFalse(Task13A.hasSameEnds("went"));
        assertFalse(Task13A.hasSameEnds("a"));
    }

    @Test
    void findsWordsWithSameFirstAndLastLetter() {
        String text = "Dad went to the dead level.\nDead DAD, a noon test! I saw Anna.";
        List<String> expected = List.of("dad", "dead", "level", "noon", "test", "anna");

        assertEquals(expected, Task13A.findWithString(text));
        assertEquals(expected, Task13A.findWithStream(text));
    }

    @Test
    void singleLetterWordsAreIgnored() {
        assertEquals(List.of(), Task13A.findWithString("a I o"));
        assertEquals(List.of(), Task13A.findWithStream("a I o"));
    }

    @Test
    void ignoresCaseAndRemovesDuplicates() {
        String text = "Dad DAD dad Anna";
        List<String> expected = List.of("dad", "anna");

        assertEquals(expected, Task13A.findWithString(text));
        assertEquals(expected, Task13A.findWithStream(text));
    }

    @Test
    void keepsOrderOfFirstAppearance() {
        String text = "noon dad noon";
        List<String> expected = List.of("noon", "dad");

        assertEquals(expected, Task13A.findWithString(text));
        assertEquals(expected, Task13A.findWithStream(text));
    }

    @Test
    void splitsWordsByPunctuationAndDigits() {
        String text = "...level!abc1aba";
        List<String> expected = List.of("level", "aba");

        assertEquals(expected, Task13A.findWithString(text));
        assertEquals(expected, Task13A.findWithStream(text));
    }

    @Test
    void emptyTextGivesEmptyList() {
        assertTrue(Task13A.findWithString("").isEmpty());
        assertTrue(Task13A.findWithStream("").isEmpty());
    }

    @Test
    void nullTextThrows() {
        assertThrows(IllegalArgumentException.class, () -> Task13A.findWithString(null));
        assertThrows(IllegalArgumentException.class, () -> Task13A.findWithStream(null));
    }
}