package com.example.orders.adapters.in.web;

import com.example.orders.application.port.in.PlaceOrderUseCase;
import com.example.orders.domain.model.OrderId;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final PlaceOrderUseCase placeOrder;

    public OrderController(PlaceOrderUseCase placeOrder) {
        this.placeOrder = placeOrder;
    }

    @PostMapping
    public ResponseEntity<String> placeOrder() {
        OrderId id = placeOrder.placeOrder();
        return ResponseEntity.ok(id.toString());
    }
}
