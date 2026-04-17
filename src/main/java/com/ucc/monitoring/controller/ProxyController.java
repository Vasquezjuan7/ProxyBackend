package com.ucc.monitoring.controller;

import com.ucc.monitoring.service.*;
import com.ucc.monitoring.repository.ServiceLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.PostConstruct;
import java.util.Map;

/**
 * Controller to expose microservice operations through the Logging Proxy.
 */
@RestController
@RequestMapping({"/api/services", "/services"})
@CrossOrigin(origins = "*")
public class ProxyController {

    @Autowired private InventoryService inventoryService;
    @Autowired private OrderService orderService;
    @Autowired private PaymentService paymentService;
    @Autowired private ServiceLogRepository repository;

    private LoggingProxy<InventoryService> inventoryProxy;
    private LoggingProxy<OrderService> orderProxy;
    private LoggingProxy<PaymentService> paymentProxy;

    @PostConstruct
    public void init() {
        inventoryProxy = new LoggingProxy<>(inventoryService, "INVENTORY", repository);
        orderProxy = new LoggingProxy<>(orderService, "ORDERS", repository);
        paymentProxy = new LoggingProxy<>(paymentService, "PAYMENTS", repository);
    }

    @PostMapping("/inventory/{operation}")
    public String inventory(@PathVariable String operation, @RequestBody(required = false) Map<String, Object> body) {
        Object param = (body != null && body.containsKey("param")) ? body.get("param") : "default";
        return inventoryProxy.execute(operation, param);
    }

    @PostMapping("/orders/{operation}")
    public String orders(@PathVariable String operation, @RequestBody(required = false) Map<String, Object> body) {
        Object param = (body != null && body.containsKey("param")) ? body.get("param") : "default";
        return orderProxy.execute(operation, param);
    }

    @PostMapping("/payments/{operation}")
    public String payments(@PathVariable String operation, @RequestBody(required = false) Map<String, Object> body) {
        Object param = (body != null && body.get("amount") != null) ? body.get("amount") : "0.0";
        return paymentProxy.execute(operation, param);
    }
}
