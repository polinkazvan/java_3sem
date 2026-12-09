package factory;

import exception.CompositionException;
import model.PopComposition;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PopCompositionFactoryTest {
    private final PopCompositionFactory factory = new PopCompositionFactory();

    @Test
    void shouldCreatePopComposition() throws CompositionException {
        String[] fields = {"POP", "Shape of You", "Ed Sheeran", "234", "1"};

        PopComposition pop = (PopComposition) factory.createComposition(fields);

        assertEquals("Shape of You", pop.getTitle());
        assertEquals(1, pop.getChartPosition());
    }

    @Test
    void shouldUseDefaultWhenChartPositionIsNegative() throws CompositionException {
        String[] fields = {"POP", "Song", "Singer", "210", "-3"};

        PopComposition pop = (PopComposition) factory.createComposition(fields);

        assertEquals(100, pop.getChartPosition());
    }

    @Test
    void shouldUseDefaultWhenChartPositionIsNotNumber() throws CompositionException {
        String[] fields = {"POP", "Song", "Singer", "210", "abc"};

        PopComposition pop = (PopComposition) factory.createComposition(fields);

        assertEquals(100, pop.getChartPosition());
    }
}