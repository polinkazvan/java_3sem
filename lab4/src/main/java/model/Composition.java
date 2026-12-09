package model;

public abstract class Composition {
    private final String title;
    private final String artist;
    private final int duration;
    private final Style style;

    protected Composition(String title, String artist, int duration, Style style) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
        this.style = style;
    }
    public String getTitle() {
        return this.title;
    }
    public String getArtist() {
        return this.artist;
    }
    public int getDuration() {
        return this.duration;
    }
    public Style getStyle() {
        return this.style;
    }
}