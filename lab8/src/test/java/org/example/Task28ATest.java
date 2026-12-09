package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Task28ATest {

    @Test
    void capitalizeFirstSkipsSpacesAndBrackets() {
        assertEquals("  (Yes) ok", Task28A.capitalizeFirst("  (yes) ok"));
        assertEquals("2nd one", Task28A.capitalizeFirst("2nd one"));
    }

    @Test
    void onlyFirstLettersOfSentencesAreCapital() {
        String text = "hELLO WORLD. this is JAVA!";
        String expected = "Hello world. This is java!";

        assertEquals(expected, Task28A.transformWithString(text));
        assertEquals(expected, Task28A.transformWithStream(text));
    }

    @Test
    void handlesEllipsisAndCombinedMarks() {
        String text = "wait... what?! no… fine";
        String expected = "Wait... What?! No… Fine";

        assertEquals(expected, Task28A.transformWithString(text));
        assertEquals(expected, Task28A.transformWithStream(text));
    }

    @Test
    void lineBreakAfterSentenceEndStartsNewSentence() {
        assertEquals("One.\nTwo", Task28A.transformWithString("one.\ntwo"));
        assertEquals("One.\nTwo", Task28A.transformWithStream("one.\ntwo"));
    }

    @Test
    void skipsQuotesAndBracketsBeforeFirstLetter() {
        String text = "end. \"yes\" it is. (maybe) not. «go» now";
        String expected = "End. \"Yes\" it is. (Maybe) not. «Go» now";

        assertEquals(expected, Task28A.transformWithString(text));
        assertEquals(expected, Task28A.transformWithStream(text));
    }

    @Test
    void pointWithoutSpaceIsNotSentenceEnd() {
        String text = "pi is 3.14 ok. hi.there";
        String expected = "Pi is 3.14 ok. Hi.there";

        assertEquals(expected, Task28A.transformWithString(text));
        assertEquals(expected, Task28A.transformWithStream(text));
    }

    @Test
    void worksWithCyrillic() {
        assertEquals("Привет. Как дела", Task28A.transformWithString("ПРИВЕТ. как ДЕЛА"));
        assertEquals("Привет. Как дела", Task28A.transformWithStream("ПРИВЕТ. как ДЕЛА"));
    }

    @Test
    void emptyTextGivesEmptyResult() {
        assertEquals("", Task28A.transformWithString(""));
        assertEquals("", Task28A.transformWithStream(""));
    }

    @Test
    void nullTextThrows() {
        assertThrows(IllegalArgumentException.class, () -> Task28A.transformWithString(null));
        assertThrows(IllegalArgumentException.class, () -> Task28A.transformWithStream(null));
    }
}