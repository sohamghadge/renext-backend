package com.renext.repository;

import com.renext.model.EntityAuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EntityAuditLogRepository extends JpaRepository<EntityAuditLog, UUID> {

    List<EntityAuditLog> findByEntityTypeAndEntityIdOrderByCreatedAtAsc(String entityType, UUID entityId);

    Optional<EntityAuditLog> findTopByEntityTypeAndEntityIdOrderByCreatedAtDesc(String entityType, UUID entityId);
}
