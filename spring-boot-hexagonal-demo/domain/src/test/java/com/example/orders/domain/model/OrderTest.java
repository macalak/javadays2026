package com.example.orders.domain.model;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.assertj.core.api.Assertions.*;

class OrderTest {

    @Test
    void confirm_changes_status_to_confirmed() {
        Order order = new Order(new OrderId(UUID.randomUUID()));
        order.confirm();
        assertThat(order.status()).isEqualTo(OrderStatus.CONFIRMED);
    }

    @Test
    void confirm_twice_throws() {
        Order order = new Order(new OrderId(UUID.randomUUID()));
        order.confirm();
        assertThatThrownBy(order::confirm)
            .isInstanceOf(IllegalStateException.class);
    }
}
