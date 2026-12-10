package test.java.com.library.repository;

import main.java.com.library.model.Book;
import main.java.com.library.repository.InMemoryLibraryItemRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class InMemoryRepositoryTest {
    @Test
    void itemsCanBeStoredAndSearchedWithoutDatabaseKnowledge() {
        InMemoryLibraryItemRepository repository = new InMemoryLibraryItemRepository();
        repository.save(new Book("b1", "Clean Code", "Martin"));
        repository.save(new Book("b2", "Effective Java", "Bloch"));
        assertEquals(1, repository.findByTitle("clean").size());
        assertEquals("b2", repository.findById("b2").orElseThrow().getId());
    }
}
