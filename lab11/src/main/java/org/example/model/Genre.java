package org.example.model;

public enum Genre {
    DRAMA("Драма"),
    COMEDY("Комедия"),
    SCI_FI("Фантастика"),
    THRILLER("Триллер"),
    HORROR("Ужасы"),
    ANIMATION("Мультфильм"),
    DOCUMENTARY("Документальный");

    private final String displayName;

    Genre(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}