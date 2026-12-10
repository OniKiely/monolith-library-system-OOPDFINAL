package test.java.com.library.factory;

import main.java.com.library.factory.BookCreator;
import main.java.com.library.factory.DvdCreator;
import main.java.com.library.factory.JournalCreator;
import main.java.com.library.model.Book;
import main.java.com.library.model.Dvd;
import main.java.com.library.model.Journal;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class LibraryItemFactoryTest {
    @Test
    void creatorsBuildTheRequestedItemType() {
        assertInstanceOf(Book.class, new BookCreator().create("b", "Book", "Author"));
        assertInstanceOf(Dvd.class, new DvdCreator().create("d", "DVD", "90"));
        assertInstanceOf(Journal.class, new JournalCreator().create("j", "Journal", "1"));
    }
}
