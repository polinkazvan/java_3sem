package org.example.model;

public class Movie extends Media {
    private final int durationMinutes;

    public Movie(int id, String title, int year, Genre genre, int durationMinutes) {
        super(id, title, year, genre);
        this.durationMinutes = durationMinutes;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    @Override
    public int getTotalMinutes() {
        return durationMinutes;
    }

    @Override
    public String getTypeCode() {
        return "MOVIE";
    }

    @Override
    public String getTypeName() {
        return "Фильм";
    }

    @Override
    public String getDetails() {
        int hours = durationMinutes / 60;
        int minutes = durationMinutes % 60;
        if (hours == 0) {
            return minutes + " мин";
        }
        if (minutes == 0) {
            return hours + " ч";
        }
        return hours + " ч " + minutes + " мин";
    }
}