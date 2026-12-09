package factory;

import exception.CompositionException;
import model.HipHopComposition;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HipHopCompositionFactoryTest {
    private final HipHopCompositionFactory factory = new HipHopCompositionFactory();

    @Test
    void shouldCreateHipHopComposition() throws CompositionException {
        String[] fields = {"HIP_HOP", "Still D.R.E.", "Dr. Dre", "270", "Snoop Dogg"};

        HipHopComposition hipHop = (HipHopComposition) factory.createComposition(fields);

        assertEquals("Still D.R.E.", hipHop.getTitle());
        assertEquals("Snoop Dogg", hipHop.getFeaturing());
    }
}