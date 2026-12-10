package main.java.com.library.factory;


import main.java.com.library.model.LibraryItem;

public abstract class LibraryItemCreator {
    public abstract LibraryItem create(String id, String title, String detail);
}
