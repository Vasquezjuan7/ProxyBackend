package com.ucc.monitoring.service;

/**
 * Generic interface for the Microservice Proxy.
 * Defines the contract for executing operations on a service.
 */
public interface MicroserviceProxy<T> {
    /**
     * Executes a specific operation on the microservice.
     * @param operation The name of the operation (e.g., "GET_ITEM", "PLACE_ORDER").
     * @param params Variadic parameters for the operation.
     * @return The result of the operation.
     */
    T execute(String operation, Object... params);
}
