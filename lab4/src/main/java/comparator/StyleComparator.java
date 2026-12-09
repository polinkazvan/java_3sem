package comparator;

import model.Composition;
import java.util.Comparator;

public class StyleComparator implements Comparator<Composition> {

    @Override
    public int compare(Composition first, Composition second) {
        int result = first.getStyle().compareTo(second.getStyle());
        if (result == 0) {
            result = first.getTitle().compareTo(second.getTitle());
        }
        return result;
    }
}