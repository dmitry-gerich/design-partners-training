package com.workshop.order;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class OrderService {

    private final OrderValidator validator;
    private final PaymentGateway paymentGateway;
    private final SecurityAuditLog auditLog;
    private final PromoCodeStore promoCodeStore;
    private final List<Order> orders = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public OrderService(OrderValidator validator, PaymentGateway paymentGateway,
                        SecurityAuditLog auditLog, PromoCodeStore promoCodeStore) {
        this.validator = validator;
        this.paymentGateway = paymentGateway;
        this.auditLog = auditLog;
        this.promoCodeStore = promoCodeStore;
    }

    public Order createOrder(List<OrderItem> items) {
        validator.validate(items);
        Order order = new Order(idGenerator.getAndIncrement(), items);
        auditLog.logOrderCreated(order.getId(), order.getTotal());
        orders.add(order);
        return order;
    }

    public Order createOrder(List<OrderItem> items, String promoCode) {
        // TODO: implement promo code support — apply discount when a valid promo code is provided
        return createOrder(items);
    }

    public Optional<Order> findById(Long id) {
        return orders.stream()
                .filter(order -> order.getId().equals(id))
                .findFirst();
    }

    public List<Order> findAll() {
        return List.copyOf(orders);
    }

    public Order processPayment(Long orderId) {
        Order order = findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
        paymentGateway.processPayment(order);
        auditLog.logPaymentProcessed(orderId);
        return order;
    }
}
