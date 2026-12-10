package main.java.com.library.exception;

public class MemberNotFoundException extends LibraryException {
    public MemberNotFoundException(String id) { super("Member not found: " + id); }
}
