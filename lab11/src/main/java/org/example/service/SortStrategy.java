package org.example.service;

import org.example.model.Media;
import java.util.List;

public interface SortStrategy {
    List<Media> sort(List<Media> items);
}