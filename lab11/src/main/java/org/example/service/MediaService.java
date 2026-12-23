package org.example.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.*;
import org.example.storage.MediaRepository;

import java.time.Year;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class MediaService {
    private static final Logger logger = LogManager.getLogger(MediaService.class);
    private static final int MIN_YEAR = 1888;
    private static final int MIN_RATING = 1;
    private static final int MAX_RATING = 10;
    private final MediaRepository repository;

    public MediaService(MediaRepository repository) {
        this.repository = repository;
    }

    public List<Media> getAll(SortStrategy strategy) {
        logger.debug("Загрузка списка, сортировка: {}", strategy);
        return strategy.sort(repository.findAll());
    }

    public Movie addMovie(String title, String yearText, Genre genre, String durationText) {
        String cleanTitle = checkTitle(title);
        int year = checkYear(yearText);
        checkGenre(genre);
        int duration = parsePositive(durationText, "Длительность", 1000);

        Movie movie = new Movie(0, cleanTitle, year, genre, duration);
        repository.add(movie);
        logger.info("Добавлен {}", movie);
        return movie;
    }

    public Series addSeries(String title, String yearText, Genre genre,
                            String seasonsText, String episodesText, String minutesText) {
        String cleanTitle = checkTitle(title);
        int year = checkYear(yearText);
        checkGenre(genre);
        int seasons = parsePositive(seasonsText, "Количество сезонов", 100);
        int episodes = parsePositive(episodesText, "Количество серий", 10000);
        int minutes = parsePositive(minutesText, "Длительность серии", 300);

        Series series = new Series(0, cleanTitle, year, genre, seasons, episodes, minutes);
        repository.add(series);
        logger.info("Добавлен {}", series);
        return series;
    }

    public void rate(Media media, int rating, String review) {
        if (rating < MIN_RATING || rating > MAX_RATING) {
            throw invalid("Оценка должна быть от " + MIN_RATING + " до " + MAX_RATING);
        }
        String cleanReview = (review == null || review.isBlank()) ? null : review.trim();

        media.rate(rating, cleanReview);
        repository.update(media);
        logger.info("Оценка {} для {}", rating, media);
    }

    public void delete(Media media) {
        repository.delete(media.getId());
        logger.info("Удалён {}", media);
    }

    public Statistics getStatistics() {
        List<Media> all = repository.findAll();
        List<Media> watchedList = all.stream()
                .filter(Media::isWatched)
                .toList();

        int total = all.size();
        int watched = watchedList.size();
        int planned = total - watched;

        int watchedMinutes = watchedList.stream()
                .mapToInt(Media::getTotalMinutes)
                .sum();

        OptionalDouble avg = watchedList.stream()
                .mapToInt(Media::getRating)
                .average();
        Double averageRating = avg.isPresent() ? avg.getAsDouble() : null;

        Map<Genre, Double> avgByGenre = watchedList.stream()
                .collect(Collectors.groupingBy(Media::getGenre,
                        Collectors.averagingInt(Media::getRating)));
        Genre favoriteGenre = avgByGenre.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);

        Statistics stats = new Statistics(total, watched, planned,
                watchedMinutes, averageRating, favoriteGenre);
        logger.debug("Статистика: {}", stats);
        return stats;
    }

    private String checkTitle(String title) {
        if (title == null || title.isBlank()) {
            throw invalid("Название не может быть пустым");
        }
        return title.trim();
    }

    private int checkYear(String yearText) {
        int maxYear = Year.now().getValue() + 1;
        int year = parseNumber(yearText, "Год");
        if (year < MIN_YEAR || year > maxYear) {
            throw invalid("Год должен быть от " + MIN_YEAR + " до " + maxYear);
        }
        return year;
    }

    private void checkGenre(Genre genre) {
        if (genre == null) {
            throw invalid("Выберите жанр");
        }
    }

    private int parsePositive(String text, String fieldName, int max) {
        int value = parseNumber(text, fieldName);
        if (value <= 0 || value > max) {
            throw invalid(fieldName + " должно быть от 1 до " + max);
        }
        return value;
    }

    private int parseNumber(String text, String fieldName) {
        if (text == null || text.isBlank()) {
            throw invalid("Поле «" + fieldName + "» не заполнено");
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw invalid("Поле «" + fieldName + "» должно быть целым числом");
        }
    }

    private ValidationException invalid(String message) {
        logger.warn("Неверный ввод: {}", message);
        return new ValidationException(message);
    }
}