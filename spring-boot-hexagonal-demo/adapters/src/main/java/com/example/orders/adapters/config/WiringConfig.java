package com.example.orders.adapters.config;

import com.example.orders.application.port.in.PlaceOrderUseCase;
import com.example.orders.application.port.out.OrderEventPublisherPort;
import com.example.orders.application.port.out.OrderRepositoryPort;
import com.example.orders.application.service.PlaceOrderService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Spring wiring stays at the boundary (adapters module).
 */
@Configuration
public class WiringConfig {

    @Bean
    PlaceOrderUseCase placeOrderUseCase(OrderRepositoryPort repo,
                                        OrderEventPublisherPort publisher) {
        return new PlaceOrderService(repo, publisher);
    }
}
