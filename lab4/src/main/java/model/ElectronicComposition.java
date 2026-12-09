package model;

public class ElectronicComposition extends Composition {
    private final int bpm;
    private final boolean isRemix;

    public ElectronicComposition(String title, String artist, int duration,
                                 int bpm, boolean isRemix) {
        super(title, artist, duration, Style.ELECTRONIC);
        this.bpm = bpm;
        this.isRemix = isRemix;
    }

    public int getBpm() {
        return this.bpm;
    }
    public boolean isRemix() {
        return this.isRemix;
    }

    @Override
    public String toString() {
        return "ElectronicComposition {" +
                "title= '" + getTitle() + '\'' +
                ", artist= '" + getArtist() + '\'' +
                ", duration= " + getDuration() + " sec" +
                ", style= " + getStyle() +
                ", bpm= " + bpm +
                ", isRemix= " + isRemix +
                '}';
    }
}