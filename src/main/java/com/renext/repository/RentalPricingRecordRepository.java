package com.renext.repository;

import com.renext.model.RentalPricingRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RentalPricingRecordRepository extends JpaRepository<RentalPricingRecord, UUID> {
}
