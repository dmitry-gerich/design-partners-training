package com.workshop.bookstore;

public class Book {

    private final String title;
    private final String author;
    private final String isbn;
    private final double price;
    private final int stock;

    public Book(String title, String author, String isbn, double price, int stock) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.stock = stock;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }
}
