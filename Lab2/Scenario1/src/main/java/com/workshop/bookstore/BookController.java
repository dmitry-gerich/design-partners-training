package com.workshop.bookstore;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookSearchService searchService;

    public BookController(BookSearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping
    public List<Book> listAll() {
        return searchService.findAll();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Book>> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String isbn) {

        if (title != null) {
            return ResponseEntity.ok(searchService.findByTitle(title));
        }
        if (author != null) {
            return ResponseEntity.ok(searchService.findByAuthor(author));
        }
        if (isbn != null) {
            return ResponseEntity.ok(searchService.findByIsbn(isbn));
        }
        return ResponseEntity.badRequest().build();
    }
}
