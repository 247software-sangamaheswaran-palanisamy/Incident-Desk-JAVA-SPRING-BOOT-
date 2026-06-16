package com.mahesh.incidentdesk.repository;

import com.mahesh.incidentdesk.domain.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, String> {

    List<AuditLog> findByIncidentIdOrderByCreatedAtDesc(String incidentId);
}
