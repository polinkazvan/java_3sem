package model;

public class JazzComposition extends Composition {
    private final String leadInstrument;

    public JazzComposition(String title, String artist, int duration, String leadInstrument) {
        super(title, artist, duration, Style.JAZZ);
        this.leadInstrument = leadInstrument;
    }

    public String getLeadInstrument() {
        return this.leadInstrument;
    }

    @Override
    public String toString() {
        return "JazzComposition {" +
                "title= '" + getTitle() + '\'' +
                ", artist= '" + getArtist() + '\'' +
                ", duration= " + getDuration() + " sec" +
                ", style= " + getStyle() +
                ", leadInstrument= '" + leadInstrument + '\'' +
                '}';
    }
}