package org.example.service;

import org.example.model.*;
import org.example.storage.MediaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MediaServiceTest {

    @Mock
    private MediaRepository repository;

    private MediaService service;

    @BeforeEach
    void setUp() {
        service = new MediaService(repository);
    }

    @Test
    @DisplayName("Корректный фильм сохраняется в репозиторий")
    void addMovie_valid_savesToRepository() {
        Movie movie = service.addMovie("Дюна", "2021", Genre.SCI_FI, "155");

        assertEquals("Дюна", movie.getTitle());
        assertEquals(2021, movie.getYear());
        assertEquals(155, movie.getTotalMinutes());
        verify(repository).add(movie);
    }

    @Test
    @DisplayName("Корректный сериал сохраняется, время = серии × минуты")
    void addSeries_valid_savesAndCountsMinutes() {
        Series series = service.addSeries("Тьма", "2017", Genre.THRILLER, "3", "26", "50");

        assertEquals(26 * 50, series.getTotalMinutes());
        verify(repository).add(series);
    }

    @Test
    @DisplayName("Пробелы по краям названия обрезаются")
    void addMovie_titleWithSpaces_isTrimmed() {
        Movie movie = service.addMovie("   Дюна  ", "2021", Genre.SCI_FI, "155");

        assertEquals("Дюна", movie.getTitle());
    }

    @Test
    @DisplayName("Пустое название → ошибка, в базу ничего не пишется")
    void addMovie_blankTitle_throws() {
        assertThrows(ValidationException.class,
                () -> service.addMovie("   ", "2021", Genre.SCI_FI, "155"));
        verify(repository, never()).add(any());
    }

    @ParameterizedTest
    @ValueSource(strings = {"1800", "3000", "-5", "abc", "", "20.5"})
    @DisplayName("Неверный год → ошибка")
    void addMovie_invalidYear_throws(String year) {
        assertThrows(ValidationException.class,
                () -> service.addMovie("Дюна", year, Genre.SCI_FI, "155"));
        verify(repository, never()).add(any());
    }

    @Test
    @DisplayName("Нулевая длительность → ошибка")
    void addMovie_zeroDuration_throws() {
        assertThrows(ValidationException.class,
                () -> service.addMovie("Дюна", "2021", Genre.SCI_FI, "0"));
    }

    @Test
    @DisplayName("Жанр не выбран → ошибка")
    void addMovie_nullGenre_throws() {
        assertThrows(ValidationException.class,
                () -> service.addMovie("Дюна", "2021", null, "155"));
    }

    @Test
    @DisplayName("Оценка отмечает запись просмотренной и сохраняет изменения")
    void rate_valid_marksWatchedAndUpdates() {
        Movie movie = new Movie(1, "Дюна", 2021, Genre.SCI_FI, 155);

        service.rate(movie, 8, "  Очень красиво  ");

        assertTrue(movie.isWatched());
        assertEquals(8, movie.getRating());
        assertEquals("Очень красиво", movie.getReview());
        verify(repository).update(movie);
    }

    @Test
    @DisplayName("Пустой отзыв сохраняется как null")
    void rate_blankReview_savesNull() {
        Movie movie = new Movie(1, "Дюна", 2021, Genre.SCI_FI, 155);

        service.rate(movie, 7, "   ");

        assertNull(movie.getReview());
    }

    @Test
    @DisplayName("Повторная оценка заменяет старую")
    void rate_again_replacesOldRating() {
        Movie movie = new Movie(1, "Дюна", 2021, Genre.SCI_FI, 155);
        service.rate(movie, 6, "Так себе");

        service.rate(movie, 9, "Пересмотрела — шедевр");

        assertEquals(9, movie.getRating());
        assertEquals("Пересмотрела — шедевр", movie.getReview());
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 11, -3})
    @DisplayName("Оценка вне 1–10 → ошибка, в базу ничего не пишется")
    void rate_outOfRange_throws(int rating) {
        Movie movie = new Movie(1, "Дюна", 2021, Genre.SCI_FI, 155);

        assertThrows(ValidationException.class, () -> service.rate(movie, rating, "отзыв"));
        verify(repository, never()).update(any());
    }

    @Test
    @DisplayName("Удаление передаёт в репозиторий id записи")
    void delete_callsRepositoryWithId() {
        Movie movie = new Movie(5, "Дюна", 2021, Genre.SCI_FI, 155);

        service.delete(movie);

        verify(repository).delete(5);
    }

    @Test
    @DisplayName("Сортировка по оценке: сначала высокие, без оценки — в конце")
    void getAll_sortByRating_highFirstUnratedLast() {
        Movie good = new Movie(1, "Хороший", 2020, Genre.DRAMA, 100);
        good.rate(7, null);
        Movie unrated = new Movie(2, "Без оценки", 2020, Genre.DRAMA, 100);
        Movie best = new Movie(3, "Лучший", 2020, Genre.DRAMA, 100);
        best.rate(10, null);
        when(repository.findAll()).thenReturn(List.of(good, unrated, best));

        List<Media> result = service.getAll(new SortByRating());

        assertEquals(List.of(best, good, unrated), result);
    }

    @Test
    @DisplayName("Сортировка по названию без учёта регистра")
    void getAll_sortByTitle_alphabetical() {
        Movie b = new Movie(1, "бэтмен", 2022, Genre.THRILLER, 176);
        Movie a = new Movie(2, "Аватар", 2009, Genre.SCI_FI, 162);
        Movie v = new Movie(3, "Вертиго", 1958, Genre.THRILLER, 128);
        when(repository.findAll()).thenReturn(List.of(b, a, v));

        List<Media> result = service.getAll(new SortByTitle());

        assertEquals(List.of(a, b, v), result);
    }

    @Test
    @DisplayName("Статистика: количество, минуты, средняя оценка, любимый жанр")
    void getStatistics_countsEverything() {
        Movie movie = new Movie(1, "Интерстеллар", 2014, Genre.SCI_FI, 120);
        movie.rate(8, null);
        Series series = new Series(2, "Во все тяжкие", 2008, Genre.DRAMA, 1, 10, 30);
        series.rate(10, null);
        Movie planned = new Movie(3, "Дюна 2", 2024, Genre.SCI_FI, 166);
        when(repository.findAll()).thenReturn(List.of(movie, series, planned));

        Statistics stats = service.getStatistics();

        assertEquals(3, stats.total());
        assertEquals(2, stats.watched());
        assertEquals(1, stats.planned());
        assertEquals(120 + 10 * 30, stats.watchedMinutes());
        assertEquals(9.0, stats.averageRating());
        assertEquals(Genre.DRAMA, stats.favoriteGenre());
    }

    @Test
    @DisplayName("Статистика пустого списка не падает")
    void getStatistics_emptyList_noCrash() {
        when(repository.findAll()).thenReturn(List.of());

        Statistics stats = service.getStatistics();

        assertEquals(0, stats.total());
        assertEquals(0, stats.watchedMinutes());
        assertNull(stats.averageRating());
        assertNull(stats.favoriteGenre());
    }
}