package main.java.com.library.model;

public class Book extends LibraryItem {
    private final String author;

    public Book(String id, String title, String author) {
        super(id, title, LibraryItemType.BOOK);
        this.author = author == null || author.isBlank() ? "Unknown" : author;
    }

    public String getAuthor() { return author; }
}
