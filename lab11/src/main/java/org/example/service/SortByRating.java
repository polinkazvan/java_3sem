package org.example.service;

import org.example.model.Media;

import java.util.Comparator;
import java.util.List;

public class SortByRating implements SortStrategy {

    @Override
    public List<Media> sort(List<Media> items) {
        return items.stream()
                .sorted(Comparator.comparing(Media::getRating,
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .toList();
    }

    @Override
    public String toString() {
        return "По оценке";
    }
}
