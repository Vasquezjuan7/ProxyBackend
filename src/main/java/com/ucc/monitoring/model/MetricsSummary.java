package com.ucc.monitoring.model;

import java.util.Map;

/**
 * DTO to represent aggregated metrics for the dashboard.
 */
public class MetricsSummary {
    private Map<String, ServiceMetrics> services;
    private long lastCallTimestamp;

    public MetricsSummary(Map<String, ServiceMetrics> services) {
        this.services = services;
        this.lastCallTimestamp = System.currentTimeMillis();
    }

    public Map<String, ServiceMetrics> getServices() { return services; }
    public long getLastCallTimestamp() { return lastCallTimestamp; }

    public static class ServiceMetrics {
        private int totalCalls;
        private double errorRate;
        private long avgDurationMs;

        public ServiceMetrics(int totalCalls, double errorRate, long avgDurationMs) {
            this.totalCalls = totalCalls;
            this.errorRate = errorRate;
            this.avgDurationMs = avgDurationMs;
        }

        public int getTotalCalls() { return totalCalls; }
        public double getErrorRate() { return errorRate; }
        public long getAvgDurationMs() { return avgDurationMs; }
    }
}
