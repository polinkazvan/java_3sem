package factory;

import exception.CompositionException;
import model.Composition;
import model.Disc;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class DiscCreator {
    private static final Logger logger = LogManager.getLogger();

    private final Map<String, CompositionFactory> factories = Map.of(
            "ROCK", new RockCompositionFactory(),
            "POP", new PopCompositionFactory(),
            "JAZZ", new JazzCompositionFactory(),
            "CLASSICAL", new ClassicalCompositionFactory(),
            "ELECTRONIC", new ElectronicCompositionFactory(),
            "HIP_HOP", new HipHopCompositionFactory()
    );

    public Disc createDisc(List<String> lines) {
        List<Composition> compositions = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.isBlank()) {
                continue;
            }

            String[] fields = line.split(";", -1);
            CompositionFactory factory = factories.get(fields[0]);

            if (factory == null) {
                logger.warn("Line {} skipped: unknown style {}", i + 1, fields[0]);
                continue;
            }

            try {
                Composition composition = factory.createComposition(fields);
                compositions.add(composition);
                logger.debug("Line {}: created {}", i + 1, composition);
            } catch (CompositionException e) {
                logger.warn("Line {} skipped: {}", i + 1, e.getMessage());
            }
        }

        logger.info("Disc created with {} compositions", compositions.size());
        return new Disc(compositions);
    }
}
