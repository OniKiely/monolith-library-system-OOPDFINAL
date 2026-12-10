package main.java.com.library.factory;


import main.java.com.library.model.Journal;
import main.java.com.library.model.LibraryItem;

public class JournalCreator extends LibraryItemCreator {
    @Override
    public LibraryItem create(String id, String title, String detail) {
        return new Journal(id, title, Integer.parseInt(detail));
    }
}
