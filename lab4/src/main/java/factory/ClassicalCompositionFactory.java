package factory;

import exception.CompositionException;
import model.ClassicalComposition;
import model.Composition;

public class ClassicalCompositionFactory extends CompositionFactory {

    @Override
    public Composition createComposition(String[] fields) throws CompositionException {
        checkFields(fields, 6);

        String title = fields[1];
        String artist = fields[2];
        int duration = parseDuration(fields[3]);
        String composer = fields[4];
        String orchestra = fields[5];

        return new ClassicalComposition(title, artist, duration, composer, orchestra);
    }
}