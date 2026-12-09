package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CompositionToStringTest {

    @Test
    void classicalToStringShouldContainFields() {
        Composition classical = new ClassicalComposition("Symphony No. 5", "Karajan", 450,
                "Beethoven", "Berlin Philharmonic");

        String text = classical.toString();

        assertTrue(text.contains("Symphony No. 5"));
        assertTrue(text.contains("Beethoven"));
    }

    @Test
    void electronicToStringShouldContainFields() {
        Composition electronic = new ElectronicComposition("Levels", "Avicii", 200, 126, true);

        String text = electronic.toString();

        assertTrue(text.contains("Levels"));
        assertTrue(text.contains("126"));
    }

    @Test
    void hipHopToStringShouldContainFields() {
        Composition hipHop = new HipHopComposition("Still D.R.E.", "Dr. Dre", 270, "Snoop Dogg");

        String text = hipHop.toString();

        assertTrue(text.contains("Still D.R.E."));
        assertTrue(text.contains("Snoop Dogg"));
    }
}