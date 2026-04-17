package com.ucc.monitoring.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Entity representing a log entry for a microservice call.
 * Persisted in the H2 Database for real-time auditing.
 */
@Data
@Entity
@Table(name = "service_logs")
@NoArgsConstructor
@AllArgsConstructor
public class ServiceLog {
    
    @Id
    @Column(length = 36)
    private String requestId;
    
    private String serviceId;
    private String operation;
    private long durationMs;
    private String status;
    private LocalDateTime timestamp;
    
    @Column(columnDefinition = "TEXT")
    private String details;
    
    @Column(columnDefinition = "TEXT")
    private String response;
}
