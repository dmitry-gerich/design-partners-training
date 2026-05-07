package com.workshop.order;

import org.springframework.stereotype.Component;

@Component
public class StubPaymentGateway implements PaymentGateway {

    @Override
    public void processPayment(Order order) {
        // Stub: mark order as paid
        order.setStatus("PAID");
    }

    @Override
    public void applyDiscount(Order order, double discountPercent) {
        // NOT IMPLEMENTED — this will throw at runtime if called
        throw new UnsupportedOperationException("applyDiscount is not implemented in the stub gateway");
    }
}
