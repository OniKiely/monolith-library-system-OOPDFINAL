package main.java.com.library.adapter;

public interface ExternalBookApi {
    ExternalBookData findByIsbn(String isbn);
}
