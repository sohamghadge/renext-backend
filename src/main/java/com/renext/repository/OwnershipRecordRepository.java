package com.renext.repository;

import com.renext.model.OwnershipRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface OwnershipRecordRepository extends JpaRepository<OwnershipRecord, UUID> {

    List<OwnershipRecord> findByReRecordId(UUID reRecordId);

    List<OwnershipRecord> findByOwnerUserId(UUID ownerUserId);

    Optional<OwnershipRecord> findFirstByReRecordIdAndIsCurrentTrue(UUID reRecordId);

    List<OwnershipRecord> findByReRecordIdOrderByCreatedAtDesc(UUID reRecordId);

    long countByIsCurrent(Boolean isCurrent);
}
