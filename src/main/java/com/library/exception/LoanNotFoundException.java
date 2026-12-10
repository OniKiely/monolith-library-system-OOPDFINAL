package main.java.com.library.exception;

public class LoanNotFoundException extends LibraryException {
    public LoanNotFoundException(String itemId, String memberId) {
        super("Active loan not found for item " + itemId + " and member " + memberId);
    }
}
