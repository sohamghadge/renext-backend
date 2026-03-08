package com.renext.repository;

import com.renext.model.SaleTransactionRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SaleTransactionRecordRepository extends JpaRepository<SaleTransactionRecord, UUID> {

    List<SaleTransactionRecord> findByAgentUserId(UUID agentUserId);

    List<SaleTransactionRecord> findBySellerUserId(UUID sellerUserId);

    List<SaleTransactionRecord> findByBuyerUserId(UUID buyerUserId);

    Page<SaleTransactionRecord> findByReRecordId(UUID reRecordId, Pageable pageable);

    Page<SaleTransactionRecord> findAll(Pageable pageable);

    long countByApprovalStatus(String approvalStatus);
}
