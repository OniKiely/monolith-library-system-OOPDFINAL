package test.java.com.library.adapter;

import main.java.com.library.adapter.*;
import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ExternalBookApiAdapterTest {
    @Test
    void translatesExternalBookFieldsToInternalBookInfo() {
        ExternalBookApi api = new MockExternalBookApi(Map.of("123", new ExternalBookData("123", "A Title", "An Author")));
        BookInfo result = new ExternalBookApiAdapter(api).findBook("123");
        assertEquals("A Title", result.getTitle());
        assertEquals("An Author", result.getAuthor());
    }
}
