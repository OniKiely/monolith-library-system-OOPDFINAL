package main.java.com.library.observer;


import main.java.com.library.model.LibraryItem;
import main.java.com.library.model.Member;

public class MemberNotificationObserver implements AvailabilityObserver {
    private final Member member;
    private String lastMessage;

    public MemberNotificationObserver(Member member) { this.member = member; }
    public void onAvailable(LibraryItem item) { lastMessage = "Notification for " + member.getName() + ": " + item.getTitle() + " is available."; }
    public String getLastMessage() { return lastMessage; }
}
