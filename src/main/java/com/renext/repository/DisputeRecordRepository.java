package com.renext.repository;

import com.renext.model.DisputeRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface DisputeRecordRepository extends JpaRepository<DisputeRecord, UUID> {

    List<DisputeRecord> findByReRecordId(UUID reRecordId);

    List<DisputeRecord> findByClaimantUserId(UUID claimantUserId);

    Page<DisputeRecord> findAll(Pageable pageable);

    long countByApprovalStatus(String approvalStatus);
}
