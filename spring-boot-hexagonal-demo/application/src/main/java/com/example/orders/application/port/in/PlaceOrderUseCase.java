package com.example.orders.application.port.in;

import com.example.orders.domain.model.OrderId;

/** Inbound port: use case */
public interface PlaceOrderUseCase {
    OrderId placeOrder();
}
