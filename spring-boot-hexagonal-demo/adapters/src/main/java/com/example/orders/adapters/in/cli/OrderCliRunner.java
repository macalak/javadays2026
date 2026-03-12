package com.example.orders.adapters.in.cli;

import com.example.orders.application.port.in.PlaceOrderUseCase;
import com.example.orders.domain.model.OrderId;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

/**
 * CLI inbound adapter.
 *
 * Usage:
 *   gradle :adapters:bootRun --args='--cli.placeOrder'
 *
 * When the flag is present, the adapter invokes the use case and prints the result.
 */
@Component
public class OrderCliRunner implements ApplicationRunner {

    private final PlaceOrderUseCase placeOrder;

    public OrderCliRunner(PlaceOrderUseCase placeOrder) {
        this.placeOrder = placeOrder;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (args.containsOption("cli.placeOrder")) {
            OrderId id = placeOrder.placeOrder();
            System.out.println("Placed order with id=" + id);
            // Exit to keep CLI usage deterministic; comment out if you want the web server to keep running.
            System.exit(0);
        }
    }
}
