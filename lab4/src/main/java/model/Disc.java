package model;

import java.util.List;

public class Disc {
    private final List<Composition> compositions;

    public Disc(List<Composition> compositions) {
        this.compositions = List.copyOf(compositions);
    }

    public List<Composition> getCompositions() {
        return this.compositions;
    }
}