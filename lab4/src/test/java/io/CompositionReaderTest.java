package io;

import exception.CompositionException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CompositionReaderTest {
    private final CompositionReader reader = new CompositionReader();

    @Test
    void shouldReadLinesFromFile() throws CompositionException {
        List<String> lines = reader.readLines("src/main/resources/compositions.txt");

        assertFalse(lines.isEmpty());
        assertEquals("ROCK;Bohemian Rhapsody;Queen;355;true", lines.get(0));
    }

    @Test
    void shouldThrowWhenFileNotFound() {
        assertThrows(CompositionException.class, () -> reader.readLines("no_such_file.txt"));
    }
}