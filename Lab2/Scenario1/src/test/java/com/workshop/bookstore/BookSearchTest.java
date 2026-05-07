package com.workshop.bookstore;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class BookSearchTest {

    private BookSearchService searchService;

    @BeforeEach
    void setUp() {
        searchService = new BookSearchService(new BookDataStore());
    }

    @Test
    void findByTitle_returnsMatchingBooks() {
        List<Book> results = searchService.findByTitle("hobbit");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getTitle()).isEqualTo("The Hobbit");
    }

    @Test
    void findByAuthor_exactCase_returnsMatchingBooks() {
        List<Book> results = searchService.findByAuthor("George Orwell");

        assertThat(results).hasSize(2);
        assertThat(results).extracting(Book::getTitle)
                .containsExactlyInAnyOrder("1984", "Animal Farm");
    }

    @Test
    void findByIsbn_returnsMatchingBook() {
        List<Book> results = searchService.findByIsbn("978-0547928227");

        assertThat(results).hasSize(1);
        assertThat(results.get(0).getTitle()).isEqualTo("The Hobbit");
    }

    @Test
    void findByTitle_noMatch_returnsEmpty() {
        List<Book> results = searchService.findByTitle("nonexistent");

        assertThat(results).isEmpty();
    }

    // --- These two tests FAIL because findByAuthor is case-sensitive ---

    @Test
    void findByAuthor_caseInsensitive_returnsMatchingBooks() {
        List<Book> results = searchService.findByAuthor("tolkien");

        assertThat(results)
                .as("Searching for 'tolkien' should match books by 'J.R.R. Tolkien'")
                .hasSize(2);
        assertThat(results).extracting(Book::getTitle)
                .containsExactlyInAnyOrder("The Hobbit", "The Lord of the Rings");
    }

    @Test
    void findByAuthor_mixedCase_returnsMatchingBooks() {
        List<Book> results = searchService.findByAuthor("george orwell");

        assertThat(results)
                .as("Searching for 'george orwell' should match books by 'George Orwell'")
                .hasSize(2);
        assertThat(results).extracting(Book::getTitle)
                .containsExactlyInAnyOrder("1984", "Animal Farm");
    }
}
