package main.java.com.library.service;

import main.java.com.library.model.LibraryItem;
import java.util.List;

public class SearchService {
    private final LibraryService libraryService;
    public SearchService(LibraryService libraryService) { this.libraryService = libraryService; }
    public List<LibraryItem> searchByTitle(String title) { return libraryService.search(title); }
}
