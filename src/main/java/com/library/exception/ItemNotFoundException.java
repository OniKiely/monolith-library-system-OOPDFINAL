package main.java.com.library.exception;

public class ItemNotFoundException extends LibraryException {
    public ItemNotFoundException(String id) { super("Library item not found: " + id); }
}
