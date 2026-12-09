package model;

public class HipHopComposition extends Composition {
    private final String featuring;

    public HipHopComposition(String title, String artist, int duration, String featuring) {
        super(title, artist, duration, Style.HIP_HOP);
        this.featuring = featuring;
    }

    public String getFeaturing() {
        return this.featuring;
    }

    @Override
    public String toString() {
        return "HipHopComposition {" +
                "title= '" + getTitle() + '\'' +
                ", artist= '" + getArtist() + '\'' +
                ", duration= " + getDuration() + " sec" +
                ", style= " + getStyle() +
                ", featuring= '" + featuring + '\'' +
                '}';
    }
}