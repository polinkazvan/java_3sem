package org.example.service;

import org.example.model.Genre;

public record Statistics(
        int total,
        int watched,
        int planned,
        int watchedMinutes,
        Double averageRating,
        Genre favoriteGenre
) {
}