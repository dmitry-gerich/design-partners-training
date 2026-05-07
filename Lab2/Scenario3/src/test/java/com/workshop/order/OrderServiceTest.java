package com.workshop.order;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService(
                new OrderValidator(),
                new StubPaymentGateway(),
                new SecurityAuditLog(),
                new PromoCodeStore()
        );
    }

    // --- Existing tests (pass) ---

    @Test
    void createOrder_validItems_createsOrder() {
        List<OrderItem> items = List.of(
                new OrderItem("Widget", 2, 10.00),
                new OrderItem("Gadget", 1, 25.00)
        );

        Order order = orderService.createOrder(items);

        assertThat(order.getId()).isNotNull();
        assertThat(order.getTotal()).isEqualTo(45.00);
        assertThat(order.getStatus()).isEqualTo("PENDING");
    }

    @Test
    void createOrder_emptyItems_throwsException() {
        assertThatThrownBy(() -> orderService.createOrder(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("at least one item");
    }

    @Test
    void findById_existingOrder_returnsOrder() {
        List<OrderItem> items = List.of(new OrderItem("Widget", 1, 10.00));
        Order created = orderService.createOrder(items);

        assertThat(orderService.findById(created.getId())).isPresent();
    }

    @Test
    void processPayment_validOrder_updatesStatus() {
        List<OrderItem> items = List.of(new OrderItem("Widget", 1, 10.00));
        Order created = orderService.createOrder(items);

        Order paid = orderService.processPayment(created.getId());

        assertThat(paid.getStatus()).isEqualTo("PAID");
    }

    @Test
    void processPayment_nonExistentOrder_throwsException() {
        assertThatThrownBy(() -> orderService.processPayment(999L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Order not found");
    }

    // --- Promo code tests (FAIL — promo code support not implemented) ---

    @Test
    void createOrder_withValidPromoCode_appliesDiscount() {
        List<OrderItem> items = List.of(
                new OrderItem("Widget", 2, 50.00)  // total = 100.00
        );

        Order order = orderService.createOrder(items, "SAVE10");

        assertThat(order.getPromoCode()).isEqualTo("SAVE10");
        assertThat(order.getTotal()).isEqualTo(90.00);  // 10% off 100.00
    }

    @Test
    void createOrder_withExpiredPromoCode_throwsException() {
        List<OrderItem> items = List.of(new OrderItem("Widget", 1, 50.00));

        assertThatThrownBy(() -> orderService.createOrder(items, "EXPIRED15"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("not active");
    }

    @Test
    void createOrder_withInvalidPromoCode_throwsException() {
        List<OrderItem> items = List.of(new OrderItem("Widget", 1, 50.00));

        assertThatThrownBy(() -> orderService.createOrder(items, "FAKECODE"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("not found");
    }
}
