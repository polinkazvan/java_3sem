package factory;

import exception.CompositionException;
import model.Composition;
import model.ElectronicComposition;

public class ElectronicCompositionFactory extends CompositionFactory {

    @Override
    public Composition createComposition(String[] fields) throws CompositionException {
        checkFields(fields, 6);

        String title = fields[1];
        String artist = fields[2];
        int duration = parseDuration(fields[3]);
        int bpm = parseIntOrDefault(fields[4], 120);
        boolean isRemix = parseBooleanOrDefault(fields[5], false);

        return new ElectronicComposition(title, artist, duration, bpm, isRemix);
    }
}