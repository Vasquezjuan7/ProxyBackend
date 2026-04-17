package com.ucc.monitoring.service;

import org.springframework.stereotype.Service;

/**
 * Real implementation for the Order Microservice.
 */
@Service
public class OrderService implements MicroserviceProxy<String> {

    @Override
    public String execute(String operation, Object... params) {
        // Simulate random failures (15% rate) for observability testing
        if (Math.random() < 0.15) {
            throw new RuntimeException("Order Processing Fault: Queue saturated during " + operation.toUpperCase());
        }

        // Simulate business logic
        try { Thread.sleep((long) (Math.random() * 800)); } catch (InterruptedException e) {}

        return switch (operation.toUpperCase()) {
            case "CREATE_ORDER" -> "Order created successfully. ID: ORD-" + Math.round(Math.random() * 9999);
            case "CANCEL_ORDER" -> "Order " + params[0] + " has been cancelled.";
            default -> "Order operation " + operation + " completed.";
        };
    }
}
