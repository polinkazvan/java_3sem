package service;

import model.Composition;
import model.Disc;
import model.JazzComposition;
import model.PopComposition;
import model.RockComposition;
import model.Style;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DiscServiceTest {
    private final DiscService service = new DiscService();

    private final Composition pop = new PopComposition("Shape of You", "Ed Sheeran", 200, 1);
    private final Composition rock = new RockComposition("Bohemian Rhapsody", "Queen", 300, true);
    private final Composition jazz = new JazzComposition("Take Five", "Dave Brubeck", 400, "Saxophone");
    private final Disc disc = new Disc(List.of(pop, rock, jazz));

    @Test
    void shouldCountTotalDuration() {
        assertEquals(900, service.getTotalDuration(disc));
    }

    @Test
    void shouldReturnZeroForEmptyDisc() {
        Disc emptyDisc = new Disc(List.of());

        assertEquals(0, service.getTotalDuration(emptyDisc));
    }

    @Test
    void shouldSortByStyle() {
        List<Composition> sorted = service.sortByStyle(disc);

        assertEquals(Style.ROCK, sorted.get(0).getStyle());
        assertEquals(Style.POP, sorted.get(1).getStyle());
        assertEquals(Style.JAZZ, sorted.get(2).getStyle());
    }

    @Test
    void shouldFindCompositionsInRange() {
        List<Composition> found = service.findByDuration(disc, 250, 350);

        assertEquals(1, found.size());
        assertEquals("Bohemian Rhapsody", found.get(0).getTitle());
    }

    @Test
    void shouldIncludeRangeBorders() {
        List<Composition> found = service.findByDuration(disc, 200, 300);

        assertEquals(2, found.size());
    }

    @Test
    void shouldReturnEmptyListWhenNothingFound() {
        List<Composition> found = service.findByDuration(disc, 1000, 2000);

        assertTrue(found.isEmpty());
    }

    @Test
    void shouldReturnEmptyListWhenRangeIsWrong() {
        List<Composition> found = service.findByDuration(disc, 400, 200);

        assertTrue(found.isEmpty());
    }
}