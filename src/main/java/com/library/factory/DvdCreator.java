package main.java.com.library.factory;


import main.java.com.library.model.Dvd;
import main.java.com.library.model.LibraryItem;

public class DvdCreator extends LibraryItemCreator {
    @Override
    public LibraryItem create(String id, String title, String detail) {
        return new Dvd(id, title, Integer.parseInt(detail));
    }
}
