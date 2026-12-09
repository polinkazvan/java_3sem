package comparator;

import model.Composition;
import model.JazzComposition;
import model.PopComposition;
import model.RockComposition;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StyleComparatorTest {
    private final StyleComparator comparator = new StyleComparator();

    @Test
    void rockShouldBeBeforePop() {
        Composition rock = new RockComposition("Song", "Band", 200, true);
        Composition pop = new PopComposition("Song", "Singer", 200, 1);

        assertTrue(comparator.compare(rock, pop) < 0);
    }

    @Test
    void jazzShouldBeAfterPop() {
        Composition jazz = new JazzComposition("Song", "Band", 200, "Piano");
        Composition pop = new PopComposition("Song", "Singer", 200, 1);

        assertTrue(comparator.compare(jazz, pop) > 0);
    }

    @Test
    void sameStyleShouldBeSortedByTitle() {
        Composition first = new RockComposition("A Song", "Band", 200, true);
        Composition second = new RockComposition("B Song", "Band", 200, true);

        assertTrue(comparator.compare(first, second) < 0);
    }

    @Test
    void sameStyleAndTitleShouldBeEqual() {
        Composition first = new RockComposition("Song", "Band", 200, true);
        Composition second = new RockComposition("Song", "Other Band", 300, false);

        assertEquals(0, comparator.compare(first, second));
    }
}