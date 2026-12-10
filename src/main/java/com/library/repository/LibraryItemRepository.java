package main.java.com.library.repository;


import main.java.com.library.model.LibraryItem;

import java.util.List;
import java.util.Optional;

public interface LibraryItemRepository {
    void save(LibraryItem item);
    Optional<LibraryItem> findById(String id);
    List<LibraryItem> findByTitle(String title);
    List<LibraryItem> findAll();
}
