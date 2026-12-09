package model;

public class ClassicalComposition extends Composition {
    private final String composer;
    private final String orchestra;

    public ClassicalComposition(String title, String artist, int duration,
                                String composer, String orchestra) {
        super(title, artist, duration, Style.CLASSICAL);
        this.composer = composer;
        this.orchestra = orchestra;
    }

    public String getComposer() {
        return this.composer;
    }
    public String getOrchestra() {
        return this.orchestra;
    }

    @Override
    public String toString() {
        return "ClassicalComposition {" +
                "title= '" + getTitle() + '\'' +
                ", artist= '" + getArtist() + '\'' +
                ", duration= " + getDuration() + " sec" +
                ", style= " + getStyle() +
                ", composer= '" + composer + '\'' +
                ", orchestra= '" + orchestra + '\'' +
                '}';
    }
}