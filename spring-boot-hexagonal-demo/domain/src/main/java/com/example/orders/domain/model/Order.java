package com.example.orders.domain.model;

import java.util.Objects;

/** Aggregate Root */
public class Order {

    private final OrderId id;
    private OrderStatus status;

    public Order(OrderId id) {
        this.id = Objects.requireNonNull(id);
        this.status = OrderStatus.CREATED;
    }

    public OrderId id() {
        return id;
    }

    public OrderStatus status() {
        return status;
    }

    public void confirm() {
        if (status != OrderStatus.CREATED) {
            throw new IllegalStateException("Order cannot be confirmed from status=" + status);
        }
        this.status = OrderStatus.CONFIRMED;
    }
}
