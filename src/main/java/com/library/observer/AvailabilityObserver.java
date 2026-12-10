package main.java.com.library.observer;


import main.java.com.library.model.LibraryItem;

public interface AvailabilityObserver {
    void onAvailable(LibraryItem item);
}
