package factory;

import exception.CompositionException;
import model.ClassicalComposition;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ClassicalCompositionFactoryTest {
    private final ClassicalCompositionFactory factory = new ClassicalCompositionFactory();

    @Test
    void shouldCreateClassicalComposition() throws CompositionException {
        String[] fields = {"CLASSICAL", "Symphony No. 5", "Herbert von Karajan", "450",
                "Beethoven", "Berlin Philharmonic"};

        ClassicalComposition classical = (ClassicalComposition) factory.createComposition(fields);

        assertEquals("Symphony No. 5", classical.getTitle());
        assertEquals("Beethoven", classical.getComposer());
        assertEquals("Berlin Philharmonic", classical.getOrchestra());
    }

    @Test
    void shouldThrowWhenOnlyFiveFields() {
        String[] fields = {"CLASSICAL", "Song", "Pianist", "300", "Mozart"};

        assertThrows(CompositionException.class, () -> factory.createComposition(fields));
    }
}