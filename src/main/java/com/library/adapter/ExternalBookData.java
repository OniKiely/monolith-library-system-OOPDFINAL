package main.java.com.library.adapter;

public class ExternalBookData {
    private final String isbn;
    private final String name;
    private final String writer;

    public ExternalBookData(String isbn, String name, String writer) { this.isbn = isbn; this.name = name; this.writer = writer; }
    public String getIsbn() { return isbn; }
    public String getName() { return name; }
    public String getWriter() { return writer; }
}
