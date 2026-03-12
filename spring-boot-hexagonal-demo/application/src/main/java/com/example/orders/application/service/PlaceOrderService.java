package com.example.orders.application.service;

import com.example.orders.application.port.in.PlaceOrderUseCase;
import com.example.orders.application.port.out.OrderEventPublisherPort;
import com.example.orders.application.port.out.OrderRepositoryPort;
import com.example.orders.domain.model.Order;
import com.example.orders.domain.model.OrderId;

import java.util.UUID;

/** Use case implementation (inside the hexagon). No Spring annotations. */
public class PlaceOrderService implements PlaceOrderUseCase {

    private final OrderRepositoryPort repository;
    private final OrderEventPublisherPort eventPublisher;

    public PlaceOrderService(OrderRepositoryPort repository,
                             OrderEventPublisherPort eventPublisher) {
        this.repository = repository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public OrderId placeOrder() {
        OrderId id = new OrderId(UUID.randomUUID());
        Order order = new Order(id);
        repository.save(order);
        eventPublisher.orderPlaced(id);
        return id;
    }
}
