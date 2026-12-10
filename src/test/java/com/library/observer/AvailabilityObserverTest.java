package test.java.com.library.observer;

import main.java.com.library.model.Book;
import main.java.com.library.model.Member;
import main.java.com.library.model.MemberType;
import main.java.com.library.observer.BookAvailabilitySubject;
import main.java.com.library.observer.MemberNotificationObserver;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AvailabilityObserverTest {
    @Test
    void subscribedMembersAreNotifiedWhenAnItemBecomesAvailable() {
        MemberNotificationObserver observer = new MemberNotificationObserver(new Member("m", "Sam", MemberType.STANDARD));
        BookAvailabilitySubject subject = new BookAvailabilitySubject();
        subject.subscribe(observer);
        subject.notifyAvailable(new Book("b", "Clean Code", "Martin"));
        assertTrue(observer.getLastMessage().contains("Clean Code"));
    }
}
