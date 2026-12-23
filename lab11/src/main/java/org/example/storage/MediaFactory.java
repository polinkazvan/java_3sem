package org.example.storage;

import org.example.model.Genre;
import org.example.model.Media;
import org.example.model.Movie;
import org.example.model.Series;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MediaFactory {
    public static Media fromRow(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String type = rs.getString("type");
        String title = rs.getString("title");
        int year = rs.getInt("year");
        Genre genre = Genre.valueOf(rs.getString("genre"));

        Media media = switch (type) {
            case "MOVIE" -> new Movie(id, title, year, genre, rs.getInt("duration"));
            case "SERIES" -> new Series(id, title, year, genre,
                    rs.getInt("seasons"),
                    rs.getInt("episodes"),
                    rs.getInt("minutes_per_episode"));
            default -> throw new SQLException("Неизвестный тип записи: " + type);
        };

        if (rs.getBoolean("watched")) {
            media.rate(rs.getInt("rating"), rs.getString("review"));
        }
        return media;
    }
}