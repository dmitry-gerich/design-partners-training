package com.workshop.bookstore;

import org.springframework.stereotype.Component;

@Component
public class PriceFormatter {

    public String format(double price) {
        return String.format("%.2f", price);
    }
}
