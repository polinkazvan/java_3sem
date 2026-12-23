package org.example.service;

import org.example.model.Media;

import java.util.Comparator;
import java.util.List;

public class SortByYear implements SortStrategy {

    @Override
    public List<Media> sort(List<Media> items) {
        return items.stream()
                .sorted(Comparator.comparingInt(Media::getYear).reversed())
                .toList();
    }

    @Override
    public String toString() {
        return "По году";
    }
}