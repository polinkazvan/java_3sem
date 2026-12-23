package org.example.model;

public class Series extends Media {
    private final int seasons;
    private final int episodes;
    private final int minutesPerEpisode;

    public Series(int id, String title, int year, Genre genre,
                  int seasons, int episodes, int minutesPerEpisode) {
        super(id, title, year, genre);
        this.seasons = seasons;
        this.episodes = episodes;
        this.minutesPerEpisode = minutesPerEpisode;
    }

    public int getSeasons() {
        return seasons;
    }

    public int getEpisodes() {
        return episodes;
    }

    public int getMinutesPerEpisode() {
        return minutesPerEpisode;
    }

    @Override
    public int getTotalMinutes() {
        return episodes * minutesPerEpisode;
    }

    @Override
    public String getTypeCode() {
        return "SERIES";
    }

    @Override
    public String getTypeName() {
        return "Сериал";
    }

    @Override
    public String getDetails() {
        return seasons + " сез., " + episodes + " сер. по " + minutesPerEpisode + " мин";
    }
}