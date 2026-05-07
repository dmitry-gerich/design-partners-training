package com.workshop.bookstore;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookSearchService {

    private final BookDataStore dataStore;

    public BookSearchService(BookDataStore dataStore) {
        this.dataStore = dataStore;
    }

    public List<Book> findByTitle(String title) {
        return dataStore.getAllBooks().stream()
                .filter(book -> book.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }

    public List<Book> findByAuthor(String author) {
        return dataStore.getAllBooks().stream()
                .filter(book -> book.getAuthor().contains(author))
                .toList();
    }

    public List<Book> findByIsbn(String isbn) {
        return dataStore.getAllBooks().stream()
                .filter(book -> book.getIsbn().equals(isbn))
                .toList();
    }

    public List<Book> findAll() {
        return dataStore.getAllBooks();
    }
}
