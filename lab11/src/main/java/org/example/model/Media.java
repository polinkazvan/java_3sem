package org.example.model;

public abstract class Media {
    private int id;
    private final String title;
    private final int year;
    private final Genre genre;
    private boolean watched;
    private Integer rating;
    private String review;

    protected Media(int id, String title, int year, Genre genre) {
        this.id = id;
        this.title = title;
        this.year = year;
        this.genre = genre;
        this.watched = false;
        this.rating = null;
        this.review = null;
    }

    public abstract int getTotalMinutes();
    public abstract String getTypeCode();
    public abstract String getTypeName();
    public abstract String getDetails();

    public void rate(int rating, String review) {
        this.watched = true;
        this.rating = rating;
        this.review = review;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public Genre getGenre() {
        return genre;
    }

    public boolean isWatched() {
        return watched;
    }

    public Integer getRating() {
        return rating;
    }

    public String getReview() {
        return review;
    }

    @Override
    public String toString() {
        return getTypeName() + " \"" + title + "\" (" + year + ")";
    }
}