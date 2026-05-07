package com.workshop.bookstore;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BookDataStore {

    private final List<Book> books = List.of(
            new Book("The Hobbit", "J.R.R. Tolkien", "978-0547928227", 14.99, 25),
            new Book("The Lord of the Rings", "J.R.R. Tolkien", "978-0544003415", 29.99, 12),
            new Book("1984", "George Orwell", "978-0451524935", 9.99, 40),
            new Book("To Kill a Mockingbird", "Harper Lee", "978-0061120084", 12.99, 18),
            new Book("Pride and Prejudice", "Jane Austen", "978-0141439518", 8.99, 30),
            new Book("The Great Gatsby", "F. Scott Fitzgerald", "978-0743273565", 10.99, 22),
            new Book("Brave New World", "Aldous Huxley", "978-0060850524", 11.99, -3),
            new Book("Animal Farm", "George Orwell", "978-0451526342", 7.99, 35)
    );

    public List<Book> getAllBooks() {
        return books;
    }
}
