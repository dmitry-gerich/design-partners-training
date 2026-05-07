package com.workshop.order;

/**
 * Payment gateway interface for processing payments.
 * Note: applyDiscount() exists in the interface but may not be fully implemented
 * in all gateway implementations. Check the implementation before calling.
 */
public interface PaymentGateway {

    void processPayment(Order order);

    void applyDiscount(Order order, double discountPercent);
}
