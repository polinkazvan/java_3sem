package model;

public class PopComposition extends Composition {
    private final int chartPosition;

    public PopComposition(String title, String artist, int duration, int chartPosition) {
        super(title, artist, duration, Style.POP);
        this.chartPosition = chartPosition;
    }

    public int getChartPosition() {
        return this.chartPosition;
    }

    @Override
    public String toString() {
        return "PopComposition {" +
                "title= '" + getTitle() + '\'' +
                ", artist= '" + getArtist() + '\'' +
                ", duration= " + getDuration() + " sec" +
                ", style= " + getStyle() +
                ", chartPosition= " + chartPosition +
                '}';
    }
}