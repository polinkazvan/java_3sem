package factory;

import model.Disc;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscCreatorTest {
    private final DiscCreator creator = new DiscCreator();

    @Test
    void shouldCreateDiscFromValidLines() {
        List<String> lines = List.of(
                "ROCK;Bohemian Rhapsody;Queen;355;true",
                "JAZZ;Take Five;Dave Brubeck;324;Saxophone"
        );

        Disc disc = creator.createDisc(lines);

        assertEquals(2, disc.getCompositions().size());
        assertEquals("Bohemian Rhapsody", disc.getCompositions().get(0).getTitle());
    }

    @Test
    void shouldSkipUnknownStyle() {
        List<String> lines = List.of("POLKA;Song;Someone;200;abc");

        Disc disc = creator.createDisc(lines);

        assertEquals(0, disc.getCompositions().size());
    }

    @Test
    void shouldSkipInvalidData() {
        List<String> lines = List.of("ROCK;Song;Band;-50;true");

        Disc disc = creator.createDisc(lines);

        assertEquals(0, disc.getCompositions().size());
    }

    @Test
    void shouldSkipBlankLines() {
        List<String> lines = List.of("", "   ");

        Disc disc = creator.createDisc(lines);

        assertEquals(0, disc.getCompositions().size());
    }

    @Test
    void shouldKeepOnlyValidLines() {
        List<String> lines = List.of(
                "ROCK;Bohemian Rhapsody;Queen;355;true",
                "POLKA;Song;Someone;200;abc",
                "",
                "JAZZ;;Nobody;300;Piano",
                "POP;Shape of You;Ed Sheeran;234;1"
        );

        Disc disc = creator.createDisc(lines);

        assertEquals(2, disc.getCompositions().size());
    }
}