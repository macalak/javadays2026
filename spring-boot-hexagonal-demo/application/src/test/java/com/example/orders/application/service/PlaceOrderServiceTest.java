package com.example.orders.application.service;

import com.example.orders.application.port.out.OrderRepositoryPort;
import com.example.orders.domain.model.Order;
import com.example.orders.domain.model.OrderId;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class PlaceOrderServiceTest {

    @Test
    void placeOrder_persists_order_via_port() {
        CapturingRepo repo = new CapturingRepo();
        PlaceOrderService service = new PlaceOrderService(repo);

        OrderId id = service.placeOrder();

        assertThat(id).isNotNull();
        assertThat(repo.saved).isNotNull();
        assertThat(repo.saved.id()).isEqualTo(id);
    }

    private static class CapturingRepo implements OrderRepositoryPort {
        Order saved;

        @Override
        public void save(Order order) {
            this.saved = order;
        }
    }
}
