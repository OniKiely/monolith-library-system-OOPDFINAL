package test.java.com.library.service;

import main.java.com.library.command.BorrowBookCommand;
import main.java.com.library.command.CommandInvoker;
import main.java.com.library.command.ReturnBookCommand;
import main.java.com.library.exception.ItemNotAvailableException;
import main.java.com.library.factory.BookCreator;
import main.java.com.library.model.Book;
import main.java.com.library.model.Member;
import main.java.com.library.model.MemberType;
import main.java.com.library.repository.InMemoryLibraryItemRepository;
import main.java.com.library.repository.InMemoryLoanRepository;
import main.java.com.library.repository.InMemoryMemberRepository;
import main.java.com.library.service.LibraryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LibraryServiceTest {
    private LibraryService service;
    private Book book;

    @BeforeEach
    void setUp() {
        service = new LibraryService(new InMemoryLibraryItemRepository(), new InMemoryMemberRepository(), new InMemoryLoanRepository());
        book = (Book) new BookCreator().create("b1", "Clean Code", "Martin");
        service.addItem(book);
        service.addMember(new Member("m1", "Taylor", MemberType.STANDARD));
        service.addMember(new Member("m2", "Morgan", MemberType.PREMIUM));
    }

    @Test
    void commandInvokerCanBorrowAndReturnAnItem() {
        CommandInvoker invoker = new CommandInvoker();
        invoker.run(new BorrowBookCommand(service, "b1", "m1"));
        assertThrows(ItemNotAvailableException.class, () -> service.borrow("b1", "m2"));
        BigDecimal fee = service.returnItem("b1", "m1", LocalDate.now().plusDays(20));
        assertEquals(new BigDecimal("3.00"), fee);
        // The item is available again after return.
        invoker.run(new BorrowBookCommand(service, "b1", "m2"));
        assertEquals(false, book.isAvailable());
    }

    @Test
    void returnCommandUsesTheApplicationService() {
        CommandInvoker invoker = new CommandInvoker();
        invoker.run(new BorrowBookCommand(service, "b1", "m1"));
        invoker.run(new ReturnBookCommand(service, "b1", "m1", LocalDate.now()));
        assertEquals(true, book.isAvailable());
    }

    @Test
    void loansCanBeRetrievedForOneMemberAndForTheWholeLibrary() {
        service.borrow("b1", "m1");
        assertEquals(1, service.getLoansForMember("m1").size());
        assertEquals(1, service.getAllLoans().size());
        assertEquals("b1", service.getActiveLoan("b1", "m1").orElseThrow().getItemId());
    }
}
