package factory;

import exception.CompositionException;
import model.Composition;
import model.RockComposition;
import model.Style;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RockCompositionFactoryTest {
    private final RockCompositionFactory factory = new RockCompositionFactory();

    @Test
    void shouldCreateRockComposition() throws CompositionException {
        String[] fields = {"ROCK", "Bohemian Rhapsody", "Queen", "355", "true"};

        Composition composition = factory.createComposition(fields);

        RockComposition rock = (RockComposition) composition;
        assertEquals("Bohemian Rhapsody", rock.getTitle());
        assertEquals("Queen", rock.getArtist());
        assertEquals(355, rock.getDuration());
        assertEquals(Style.ROCK, rock.getStyle());
        assertTrue(rock.hasGuitarSolo());
    }

    @Test
    void shouldUseDefaultWhenSoloIsInvalid() throws CompositionException {
        String[] fields = {"ROCK", "Song", "Band", "240", "maybe"};

        RockComposition rock = (RockComposition) factory.createComposition(fields);

        assertFalse(rock.hasGuitarSolo());
    }

    @Test
    void shouldThrowWhenWrongFieldCount() {
        String[] fields = {"ROCK", "Song", "Band", "240"};

        assertThrows(CompositionException.class, () -> factory.createComposition(fields));
    }

    @Test
    void shouldThrowWhenTitleIsEmpty() {
        String[] fields = {"ROCK", "", "Band", "240", "true"};

        assertThrows(CompositionException.class, () -> factory.createComposition(fields));
    }

    @Test
    void shouldThrowWhenArtistIsEmpty() {
        String[] fields = {"ROCK", "Song", "", "240", "true"};

        assertThrows(CompositionException.class, () -> factory.createComposition(fields));
    }

    @Test
    void shouldThrowWhenDurationIsNegative() {
        String[] fields = {"ROCK", "Song", "Band", "-50", "true"};

        assertThrows(CompositionException.class, () -> factory.createComposition(fields));
    }

    @Test
    void shouldThrowWhenDurationIsNotNumber() {
        String[] fields = {"ROCK", "Song", "Band", "abc", "true"};

        assertThrows(CompositionException.class, () -> factory.createComposition(fields));
    }

    @Test
    void shouldCreateRockWithoutSolo() throws CompositionException {
        String[] fields = {"ROCK", "Song", "Band", "240", "false"};

        RockComposition rock = (RockComposition) factory.createComposition(fields);

        assertFalse(rock.hasGuitarSolo());
    }
}