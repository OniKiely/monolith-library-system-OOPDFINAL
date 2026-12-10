package main.java.com.library.repository;

import main.java.com.library.model.LibraryItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryLibraryItemRepository implements LibraryItemRepository {
    private final Map<String, LibraryItem> items = new ConcurrentHashMap<>();

    public void save(LibraryItem item) { items.put(item.getId(), item); }
    public Optional<LibraryItem> findById(String id) { return Optional.ofNullable(items.get(id)); }
    public List<LibraryItem> findByTitle(String title) {
        String query = title.toLowerCase();
        return items.values().stream().filter(item -> item.getTitle().toLowerCase().contains(query)).toList();
    }
    public List<LibraryItem> findAll() { return new ArrayList<>(items.values()); }
}
