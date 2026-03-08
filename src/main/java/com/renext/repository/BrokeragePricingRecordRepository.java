package com.renext.repository;

import com.renext.model.BrokeragePricingRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BrokeragePricingRecordRepository extends JpaRepository<BrokeragePricingRecord, UUID> {
}
