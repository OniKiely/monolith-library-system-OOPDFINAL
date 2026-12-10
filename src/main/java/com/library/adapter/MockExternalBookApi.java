package main.java.com.library.adapter;

import java.util.Map;

public class MockExternalBookApi implements ExternalBookApi {
    private final Map<String, ExternalBookData> data;
    public MockExternalBookApi(Map<String, ExternalBookData> data) { this.data = data; }
    public ExternalBookData findByIsbn(String isbn) { return data.get(isbn); }
}
