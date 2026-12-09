package factory;

import exception.CompositionException;
import model.Composition;
import model.RockComposition;

public class RockCompositionFactory extends CompositionFactory {

    @Override
    public Composition createComposition(String[] fields) throws CompositionException {
        checkFields(fields, 5);

        String title = fields[1];
        String artist = fields[2];
        int duration = parseDuration(fields[3]);
        boolean hasGuitarSolo = parseBooleanOrDefault(fields[4], false);

        return new RockComposition(title, artist, duration, hasGuitarSolo);
    }
}