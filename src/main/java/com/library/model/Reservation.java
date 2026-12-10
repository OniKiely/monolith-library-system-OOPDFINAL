package main.java.com.library.model;

public class Reservation {
    private final String itemId;
    private final String memberId;

    public Reservation(String itemId, String memberId) {
        this.itemId = itemId;
        this.memberId = memberId;
    }

    public String getItemId() { return itemId; }
    public String getMemberId() { return memberId; }
}
