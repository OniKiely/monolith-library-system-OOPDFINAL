package main.java.com.library.model;

import java.util.Objects;

public abstract class LibraryItem {
    private final String id;
    private final String title;
    private final LibraryItemType type;
    private boolean available = true;

    protected LibraryItem(String id, String title, LibraryItemType type) {
        if (id == null || id.isBlank() || title == null || title.isBlank()) {
            throw new IllegalArgumentException("Item id and title are required.");
        }
        this.id = id;
        this.title = title;
        this.type = Objects.requireNonNull(type);
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public LibraryItemType getType() { return type; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return id + " - " + title + " (" + type + ") - " + (available ? "available" : "unavailable");
    }
}
