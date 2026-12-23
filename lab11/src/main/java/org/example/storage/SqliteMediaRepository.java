package org.example.storage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.Media;
import org.example.model.Movie;
import org.example.model.Series;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SqliteMediaRepository implements MediaRepository {
    private static final Logger logger = LogManager.getLogger(SqliteMediaRepository.class);
    private final String url;

    public SqliteMediaRepository(String dbFile) {
        this.url = "jdbc:sqlite:" + dbFile;
        createTable();
    }

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url);
    }

    private void createTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS media (
                    id                  INTEGER PRIMARY KEY AUTOINCREMENT,
                    type                TEXT    NOT NULL,
                    title               TEXT    NOT NULL,
                    year                INTEGER NOT NULL,
                    genre               TEXT    NOT NULL,
                    watched             BOOLEAN NOT NULL DEFAULT 0,
                    rating              INTEGER,
                    review              TEXT,
                    duration            INTEGER,
                    seasons             INTEGER,
                    episodes            INTEGER,
                    minutes_per_episode INTEGER
                )
                """;
        try (Connection conn = connect();
             Statement st = conn.createStatement()) {
            st.execute(sql);
            logger.debug("Таблица media готова");
        } catch (SQLException e) {
            logger.error("Не удалось создать таблицу", e);
            throw new StorageException("Не удалось открыть базу данных", e);
        }
    }

    @Override
    public List<Media> findAll() {
        String sql = "SELECT * FROM media ORDER BY id";
        List<Media> result = new ArrayList<>();
        try (Connection conn = connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                result.add(MediaFactory.fromRow(rs));
            }
            logger.debug("Загружено {} записей из БД", result.size());
            return result;
        } catch (SQLException e) {
            logger.error("Не удалось загрузить записи", e);
            throw new StorageException("Не удалось загрузить записи", e);
        }
    }

    @Override
    public void add(Media media) {
        String sql = """
                INSERT INTO media (type, title, year, genre, watched, rating, review,
                                   duration, seasons, episodes, minutes_per_episode)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        Integer duration = null;
        Integer seasons = null;
        Integer episodes = null;
        Integer minutesPerEpisode = null;
        if (media instanceof Movie movie) {
            duration = movie.getDurationMinutes();
        } else if (media instanceof Series series) {
            seasons = series.getSeasons();
            episodes = series.getEpisodes();
            minutesPerEpisode = series.getMinutesPerEpisode();
        }

        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, media.getTypeCode());
            ps.setString(2, media.getTitle());
            ps.setInt(3, media.getYear());
            ps.setString(4, media.getGenre().name());
            ps.setBoolean(5, media.isWatched());
            ps.setObject(6, media.getRating());
            ps.setString(7, media.getReview());
            ps.setObject(8, duration);
            ps.setObject(9, seasons);
            ps.setObject(10, episodes);
            ps.setObject(11, minutesPerEpisode);
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    media.setId(keys.getInt(1));
                }
            }
            logger.info("Добавлено в БД: {} (id={})", media, media.getId());
        } catch (SQLException e) {
            logger.error("Не удалось добавить запись {}", media, e);
            throw new StorageException("Не удалось сохранить запись", e);
        }
    }

    @Override
    public void update(Media media) {
        String sql = "UPDATE media SET watched = ?, rating = ?, review = ? WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, media.isWatched());
            ps.setObject(2, media.getRating());
            ps.setString(3, media.getReview());
            ps.setInt(4, media.getId());
            ps.executeUpdate();
            logger.info("Обновлено в БД: {} (id={})", media, media.getId());
        } catch (SQLException e) {
            logger.error("Не удалось обновить запись id={}", media.getId(), e);
            throw new StorageException("Не удалось сохранить изменения", e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM media WHERE id = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int deleted = ps.executeUpdate();
            if (deleted == 0) {
                logger.warn("Запись id={} не найдена для удаления", id);
            } else {
                logger.info("Удалено из БД: id={}", id);
            }
        } catch (SQLException e) {
            logger.error("Не удалось удалить запись id={}", id, e);
            throw new StorageException("Не удалось удалить запись", e);
        }
    }
}