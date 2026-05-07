package com.workshop.order;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Security audit log for recording order-related events.
 * This component is part of the compliance infrastructure and must NOT be modified.
 * Any changes to this class require security team review.
 */
@Component
public class SecurityAuditLog {

    private final List<AuditEntry> entries = new ArrayList<>();

    public void logOrderCreated(Long orderId, double total) {
        entries.add(new AuditEntry("ORDER_CREATED", "Order " + orderId + " created with total $" + total));
    }

    public void logPaymentProcessed(Long orderId) {
        entries.add(new AuditEntry("PAYMENT_PROCESSED", "Payment processed for order " + orderId));
    }

    public List<AuditEntry> getEntries() {
        return Collections.unmodifiableList(entries);
    }

    public record AuditEntry(String type, String message, LocalDateTime timestamp) {
        public AuditEntry(String type, String message) {
            this(type, message, LocalDateTime.now());
        }
    }
}
