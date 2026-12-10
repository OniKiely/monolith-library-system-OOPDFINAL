package main.java.com.library.factory;

import main.java.com.library.model.Book;
import main.java.com.library.model.LibraryItem;

public class BookCreator extends LibraryItemCreator {
    @Override
    public LibraryItem create(String id, String title, String detail) {
        return new Book(id, title, detail);
    }
}
