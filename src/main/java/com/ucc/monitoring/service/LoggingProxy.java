package com.ucc.monitoring.service;

import com.ucc.monitoring.model.ServiceLog;
import com.ucc.monitoring.repository.ServiceLogRepository;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Proxy implementation for monitoring and auditing microservice calls.
 * Records execution metrics and persists them to the H2 database.
 */
public class LoggingProxy<T> implements MicroserviceProxy<String> {

    private final MicroserviceProxy<String> realService;
    private final String serviceId;
    private final ServiceLogRepository repository;

    @SuppressWarnings("unchecked")
    public LoggingProxy(T realService, String serviceId, ServiceLogRepository repository) {
        this.realService = (MicroserviceProxy<String>) realService;
        this.serviceId = serviceId;
        this.repository = repository;
    }

    @Override
    public String execute(String operation, Object... params) {
        long startTime = System.currentTimeMillis();
        String status = "SUCCESS";
        String response = "";
        
        try {
            // Forward the call to the real service
            response = realService.execute(operation, params);
        } catch (Exception e) {
            status = "ERROR";
            response = "Error: " + e.getMessage();
        }

        long duration = System.currentTimeMillis() - startTime;
        
        // Persist the log using the repository
        ServiceLog log = new ServiceLog(
            UUID.randomUUID().toString(),
            serviceId,
            operation,
            duration,
            status,
            LocalDateTime.now(),
            (params != null && params.length > 0) ? params[0].toString() : "{}",
            response
        );
        
        repository.save(log);
        
        return response;
    }
}
