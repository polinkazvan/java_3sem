package factory;

import exception.CompositionException;
import model.Composition;
import model.PopComposition;

public class PopCompositionFactory extends CompositionFactory {

    @Override
    public Composition createComposition(String[] fields) throws CompositionException {
        checkFields(fields, 5);

        String title = fields[1];
        String artist = fields[2];
        int duration = parseDuration(fields[3]);
        int chartPosition = parseIntOrDefault(fields[4], 100);

        return new PopComposition(title, artist, duration, chartPosition);
    }
}