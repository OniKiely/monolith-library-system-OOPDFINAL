package main.java.com.library.adapter;

public class ExternalBookApiAdapter implements BookInfoProvider {
    private final ExternalBookApi api;
    public ExternalBookApiAdapter(ExternalBookApi api) { this.api = api; }
    public BookInfo findBook(String identifier) {
        ExternalBookData data = api.findByIsbn(identifier);
        return data == null ? null : new BookInfo(data.getIsbn(), data.getName(), data.getWriter());
    }
}
