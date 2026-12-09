package model;

public class RockComposition extends Composition {
    private final boolean hasGuitarSolo;

    public RockComposition(String title, String artist, int duration, boolean hasGuitarSolo) {
        super(title, artist, duration, Style.ROCK);
        this.hasGuitarSolo = hasGuitarSolo;
    }

    public boolean hasGuitarSolo() {
        return this.hasGuitarSolo;
    }

    @Override
    public String toString() {
        return "RockComposition {" +
                "title= '" + getTitle() + '\'' +
                ", artist= '" + getArtist() + '\'' +
                ", duration= " + getDuration() + " sec" +
                ", style= " + getStyle() +
                ", hasGuitarSolo= " + hasGuitarSolo +
                '}';
    }
}