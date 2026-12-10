package main.java.com.library.command;

import main.java.com.library.service.LibraryService;
import main.java.com.library.model.Loan;

public class BorrowBookCommand implements Command {
    private final LibraryService service;
    private final String itemId;
    private final String memberId;
    private Loan loan;
    public BorrowBookCommand(LibraryService service, String itemId, String memberId) {
        this.service = service;
        this.itemId = itemId;
        this.memberId = memberId;
    }
    public void execute() { loan = service.borrow(itemId, memberId); }
    public Loan getLoan() { return loan; }
}
