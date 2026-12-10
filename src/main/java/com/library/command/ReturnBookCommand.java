package main.java.com.library.command;

import main.java.com.library.service.LibraryService;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ReturnBookCommand implements Command {
    private final LibraryService service;
    private final String itemId;
    private final String memberId;
    private final LocalDate returnDate;
    private BigDecimal fee;
    public ReturnBookCommand(LibraryService service, String itemId, String memberId, LocalDate returnDate) {
        this.service = service;
        this.itemId = itemId;
        this.memberId = memberId;
        this.returnDate = returnDate;
    }
    public void execute() {
        fee = service.returnItem(itemId, memberId, returnDate);
    }

    public BigDecimal getFee() { return fee; }
}
