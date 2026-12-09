package service;

import comparator.StyleComparator;
import model.Composition;
import model.Disc;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.ArrayList;
import java.util.List;

public class DiscService {
    private static final Logger logger = LogManager.getLogger();

    public int getTotalDuration(Disc disc) {
        int total = 0;
        for (Composition composition : disc.getCompositions()) {
            total += composition.getDuration();
        }
        logger.info("Total duration: {} sec", total);
        return total;
    }

    public List<Composition> sortByStyle(Disc disc) {
        List<Composition> sorted = new ArrayList<>(disc.getCompositions());
        sorted.sort(new StyleComparator());
        logger.info("Compositions sorted by style");
        return sorted;
    }

    public List<Composition> findByDuration(Disc disc, int min, int max) {
        List<Composition> found = new ArrayList<>();
        if (min > max) {
            logger.warn("Wrong range: min {} is greater than max {}", min, max);
            return found;
        }
        for (Composition composition : disc.getCompositions()) {
            int duration = composition.getDuration();
            if (duration >= min && duration <= max) {
                found.add(composition);
            }
        }
        logger.info("Found {} compositions with duration from {} to {} sec", found.size(), min, max);
        return found;
    }
}