package com.renext.repository;

import com.renext.model.SalePricingRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface SalePricingRecordRepository extends JpaRepository<SalePricingRecord, UUID> {
}
