package main.java.com.library.model;

public class Journal extends LibraryItem {
    private final int issueNumber;

    public Journal(String id, String title, int issueNumber) {
        super(id, title, LibraryItemType.JOURNAL);
        if (issueNumber <= 0) throw new IllegalArgumentException("Issue number must be positive.");
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() { return issueNumber; }
}
