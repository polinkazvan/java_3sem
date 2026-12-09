package factory;

import exception.CompositionException;
import model.Composition;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class CompositionFactory {
    private static final Logger logger = LogManager.getLogger();

    public abstract Composition createComposition(String[] fields) throws CompositionException;

    protected void checkFields(String[] fields, int expectedCount) throws CompositionException {
        if (fields.length != expectedCount) {
            throw new CompositionException("Expected " + expectedCount + " fields, got " + fields.length);
        }
        if (fields[1].isEmpty()) {
            throw new CompositionException("Title is empty");
        }
        if (fields[2].isEmpty()) {
            throw new CompositionException("Artist is empty");
        }
    }

    protected int parseDuration(String value) throws CompositionException {
        int duration;
        try {
            duration = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new CompositionException("Duration is not a number: " + value);
        }
        if (duration <= 0) {
            throw new CompositionException("Duration must be positive: " + value);
        }
        return duration;
    }

    protected int parseIntOrDefault(String value, int defaultValue) {
        try {
            int result = Integer.parseInt(value);
            if (result > 0) {
                return result;
            }
            logger.warn("Value must be positive: '{}', default {} used", value, defaultValue);
        } catch (NumberFormatException e) {
            logger.warn("Not a number: '{}', default {} used", value, defaultValue);
        }
        return defaultValue;
    }

    protected boolean parseBooleanOrDefault(String value, boolean defaultValue) {
        if (value.equals("true") || value.equals("false")) {
            return Boolean.parseBoolean(value);
        }
        logger.warn("Invalid value '{}', default {} used", value, defaultValue);
        return defaultValue;
    }
}