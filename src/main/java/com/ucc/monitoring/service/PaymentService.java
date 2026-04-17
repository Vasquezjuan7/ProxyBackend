package com.ucc.monitoring.service;

import org.springframework.stereotype.Service;

/**
 * Real implementation for the Payment Microservice.
 * Includes simulation of random failures (10% rate).
 */
@Service
public class PaymentService implements MicroserviceProxy<String> {

    @Override
    public String execute(String operation, Object... params) {
        // Simulate business logic
        try { Thread.sleep((long) (Math.random() * 1000)); } catch (InterruptedException e) {}

        // Requirement: 10% of calls to PaymentService fail intentionally
        if (Math.random() < 0.10) {
            throw new RuntimeException("Payment Gateway Timeout: Unable to authorize transaction.");
        }

        return switch (operation.toUpperCase()) {
            case "PROCESS_PAYMENT" -> "Payment of $" + params[0] + " processed successfully.";
            case "REFUND" -> "Refund for transaction " + params[0] + " issued.";
            default -> "Payment operation " + operation + " completed.";
        };
    }
}
