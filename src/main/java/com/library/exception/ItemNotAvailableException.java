package main.java.com.library.exception;

public class ItemNotAvailableException extends LibraryException {
    public ItemNotAvailableException(String title) { super("Item is not available: " + title); }
}
