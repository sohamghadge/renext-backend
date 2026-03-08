package com.renext.repository;

import com.renext.model.ApprovalWorkflowStep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ApprovalWorkflowStepRepository extends JpaRepository<ApprovalWorkflowStep, UUID> {

    List<ApprovalWorkflowStep> findByEntityTypeAndEntityIdOrderByStepNumberAsc(String entityType, UUID entityId);

    Optional<ApprovalWorkflowStep> findFirstByEntityTypeAndEntityIdAndStatusOrderByStepNumberAsc(
            String entityType, UUID entityId, String status);

    List<ApprovalWorkflowStep> findByRequiredUserIdAndStatus(UUID userId, String status);

    List<ApprovalWorkflowStep> findByRequiredRoleAndStatus(String role, String status);

    Optional<ApprovalWorkflowStep> findByEntityTypeAndEntityIdAndStepNumber(
            String entityType, UUID entityId, int stepNumber);

    long countByEntityTypeAndEntityIdAndStatus(String entityType, UUID entityId, String status);

    long countByEntityTypeAndEntityId(String entityType, UUID entityId);
}
