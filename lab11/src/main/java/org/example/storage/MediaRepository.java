package org.example.storage;

import org.example.model.Media;
import java.util.List;

public interface MediaRepository {
    List<Media> findAll();
    void add(Media media);
    void update(Media media);
    void delete(int id);
}