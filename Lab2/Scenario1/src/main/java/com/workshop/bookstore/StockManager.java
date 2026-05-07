package com.workshop.bookstore;

import org.springframework.stereotype.Component;

@Component
public class StockManager {

    public int getAvailableStock(Book book) {
        return book.getStock();
    }
}
