package com.workshop.order;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderValidator {

    public void validate(List<OrderItem> items) {
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must contain at least one item");
        }
        for (OrderItem item : items) {
            if (item.getQuantity() <= 0) {
                throw new IllegalArgumentException("Item quantity must be positive: " + item.getName());
            }
            if (item.getUnitPrice() <= 0) {
                throw new IllegalArgumentException("Item price must be positive: " + item.getName());
            }
        }
        double total = items.stream().mapToDouble(OrderItem::getSubtotal).sum();
        if (total > 10000) {
            throw new IllegalArgumentException("Order total cannot exceed $10,000");
        }
    }
}
