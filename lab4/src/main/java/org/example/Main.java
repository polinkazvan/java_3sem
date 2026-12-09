package org.example;

import exception.CompositionException;
import factory.DiscCreator;
import io.CompositionReader;
import model.Composition;
import model.Disc;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import service.DiscService;
import java.util.List;

public class Main {
    private static final Logger logger = LogManager.getLogger();
    private static final String FILE_PATH = "src/main/resources/compositions.txt";

    public static void main(String[] args) {
        CompositionReader reader = new CompositionReader();
        DiscCreator creator = new DiscCreator();
        DiscService service = new DiscService();

        try {
            List<String> lines = reader.readLines(FILE_PATH);
            Disc disc = creator.createDisc(lines);
            int total = service.getTotalDuration(disc);
            logger.info("Disc duration: {} min {} sec", total / 60, total % 60);
            List<Composition> sorted = service.sortByStyle(disc);
            for (Composition composition : sorted) {
                logger.info("{}", composition);
            }
            List<Composition> found = service.findByDuration(disc, 300, 400);
            for (Composition composition : found) {
                logger.info("Found: {}", composition);
            }
        } catch (CompositionException e) {
            logger.error("Program stopped: {}", e.getMessage());
        }
    }
}