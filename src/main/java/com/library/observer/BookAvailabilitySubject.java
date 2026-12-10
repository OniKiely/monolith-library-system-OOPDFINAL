package main.java.com.library.observer;

import main.java.com.library.model.LibraryItem;

import java.util.ArrayList;
import java.util.List;

public class BookAvailabilitySubject {
    private final List<AvailabilityObserver> observers = new ArrayList<>();
    public void subscribe(AvailabilityObserver observer) { observers.add(observer); }
    public void unsubscribe(AvailabilityObserver observer) { observers.remove(observer); }
    public void notifyAvailable(LibraryItem item) { observers.forEach(observer -> observer.onAvailable(item)); }
}
