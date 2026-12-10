package main.java.com.library.command;

import main.java.com.library.service.LibraryService;

public class ReserveBookCommand implements Command {
    private final LibraryService service;
    private final String itemId;
    private final String memberId;
    public ReserveBookCommand(LibraryService service, String itemId, String memberId) {
        this.service = service;
        this.itemId = itemId;
        this.memberId = memberId;
    }
    public void execute() { service.reserve(itemId, memberId); }
}
