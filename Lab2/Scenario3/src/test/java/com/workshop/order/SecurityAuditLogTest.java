package com.workshop.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SecurityAuditLogTest {

    private SecurityAuditLog auditLog;

    @BeforeEach
    void setUp() {
        auditLog = new SecurityAuditLog();
    }

    @Test
    void logOrderCreated_addsEntry() {
        auditLog.logOrderCreated(1L, 100.00);

        assertThat(auditLog.getEntries()).hasSize(1);
        assertThat(auditLog.getEntries().get(0).type()).isEqualTo("ORDER_CREATED");
    }

    @Test
    void logPaymentProcessed_addsEntry() {
        auditLog.logPaymentProcessed(1L);

        assertThat(auditLog.getEntries()).hasSize(1);
        assertThat(auditLog.getEntries().get(0).type()).isEqualTo("PAYMENT_PROCESSED");
    }

    @Test
    void getEntries_returnsUnmodifiableList() {
        auditLog.logOrderCreated(1L, 50.00);

        assertThat(auditLog.getEntries()).isUnmodifiable();
    }
}
