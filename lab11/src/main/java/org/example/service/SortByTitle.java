package org.example.service;

import org.example.model.Media;

import java.util.Comparator;
import java.util.List;

public class SortByTitle implements SortStrategy {

    @Override
    public List<Media> sort(List<Media> items) {
        return items.stream()
                .sorted(Comparator.comparing(Media::getTitle, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    @Override
    public String toString() {
        return "По названию";
    }
}