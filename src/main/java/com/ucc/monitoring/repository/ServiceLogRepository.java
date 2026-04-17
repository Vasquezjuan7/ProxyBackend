package com.ucc.monitoring.repository;

import com.ucc.monitoring.model.ServiceLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for ServiceLog entities.
 * Handles persistence operations in the H2 Database.
 */
@Repository
public interface ServiceLogRepository extends JpaRepository<ServiceLog, String> {
    List<ServiceLog> findAllByOrderByTimestampDesc();
}
