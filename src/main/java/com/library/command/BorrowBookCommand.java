package main.java.com.library.command;

import main.java.com.library.service.LibraryService;

public class BorrowBookCommand implements Command {
    private final LibraryService service;
    private final String itemId;
    private final String memberId;
    public BorrowBookCommand(LibraryService service, String itemId, String memberId) { this.service = service; this.itemId = itemId; this.memberId = memberId; }
    public void execute() { service.borrow(itemId, memberId); }
}
