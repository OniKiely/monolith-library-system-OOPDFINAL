package main.java.com.library.model;

import java.time.LocalDate;

public class Loan {
    private final String itemId;
    private final String memberId;
    private final LocalDate borrowedOn;
    private final LocalDate dueOn;
    private LocalDate returnedOn;

    public Loan(String itemId, String memberId, LocalDate borrowedOn, LocalDate dueOn) {
        this.itemId = itemId;
        this.memberId = memberId;
        this.borrowedOn = borrowedOn;
        this.dueOn = dueOn;
    }

    public String getItemId() { return itemId; }
    public String getMemberId() { return memberId; }
    public LocalDate getBorrowedOn() { return borrowedOn; }
    public LocalDate getDueOn() { return dueOn; }
    public LocalDate getReturnedOn() { return returnedOn; }
    public boolean isReturned() { return returnedOn != null; }
    public void markReturned(LocalDate date) { returnedOn = date; }
}
