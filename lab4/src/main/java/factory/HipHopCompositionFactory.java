package factory;

import exception.CompositionException;
import model.Composition;
import model.HipHopComposition;

public class HipHopCompositionFactory extends CompositionFactory {

    @Override
    public Composition createComposition(String[] fields) throws CompositionException {
        checkFields(fields, 5);

        String title = fields[1];
        String artist = fields[2];
        int duration = parseDuration(fields[3]);
        String featuring = fields[4];

        return new HipHopComposition(title, artist, duration, featuring);
    }
}