package com.renext.repository;

import com.renext.model.RentalTransactionRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RentalTransactionRecordRepository extends JpaRepository<RentalTransactionRecord, UUID> {

    List<RentalTransactionRecord> findByAgentUserId(UUID agentUserId);

    List<RentalTransactionRecord> findByLeaserUserId(UUID leaserUserId);

    List<RentalTransactionRecord> findByTenantUserId(UUID tenantUserId);

    Page<RentalTransactionRecord> findByReRecordId(UUID reRecordId, Pageable pageable);

    Page<RentalTransactionRecord> findAll(Pageable pageable);

    long countByApprovalStatus(String approvalStatus);
}
