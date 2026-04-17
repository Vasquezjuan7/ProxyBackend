package com.ucc.monitoring.service;

import org.springframework.stereotype.Service;

/**
 * Real implementation for the Inventory Microservice.
 */
@Service
public class InventoryService implements MicroserviceProxy<String> {

    @Override
    public String execute(String operation, Object... params) {
        // Simulate random failures (15% rate) for observability testing
        if (Math.random() < 0.15) {
            throw new RuntimeException("Inventory Database Connection Refused: " + operation.toUpperCase());
        }
        
        // Simulate business logic
        try { Thread.sleep((long) (Math.random() * 500)); } catch (InterruptedException e) {}
        
        return switch (operation.toUpperCase()) {
            case "CHECK_STOCK" -> "Stock for item " + params[0] + ": 42 units.";
            case "UPDATE_STOCK" -> "Stock updated for item " + params[0] + ".";
            default -> "Inventory operation " + operation + " completed.";
        };
    }
}
