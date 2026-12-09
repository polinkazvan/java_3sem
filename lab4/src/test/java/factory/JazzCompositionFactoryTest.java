package factory;

import exception.CompositionException;
import model.JazzComposition;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JazzCompositionFactoryTest {
    private final JazzCompositionFactory factory = new JazzCompositionFactory();

    @Test
    void shouldCreateJazzComposition() throws CompositionException {
        String[] fields = {"JAZZ", "Take Five", "Dave Brubeck", "324", "Saxophone"};

        JazzComposition jazz = (JazzComposition) factory.createComposition(fields);

        assertEquals("Take Five", jazz.getTitle());
        assertEquals("Saxophone", jazz.getLeadInstrument());
    }
}