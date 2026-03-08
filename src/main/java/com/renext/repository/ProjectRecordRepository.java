package com.renext.repository;

import com.renext.model.ProjectRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProjectRecordRepository extends JpaRepository<ProjectRecord, UUID> {

    List<ProjectRecord> findByAgentUserId(UUID agentUserId);

    List<ProjectRecord> findByDeveloperUserId(UUID developerUserId);

    Page<ProjectRecord> findAll(Pageable pageable);

    long countByApprovalStatus(String approvalStatus);
}
