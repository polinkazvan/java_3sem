package io;

import exception.CompositionException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CompositionReader {
    private static final Logger logger = LogManager.getLogger();

    public List<String> readLines(String filePath) throws CompositionException {
        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            logger.info("Read {} lines from {}", lines.size(), filePath);
            return lines;
        } catch (IOException e) {
            logger.error("Cannot read file {}", filePath);
            throw new CompositionException("Cannot read file " + filePath, e);
        }
    }
}