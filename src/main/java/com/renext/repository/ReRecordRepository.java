package com.renext.repository;

import com.renext.model.ReRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReRecordRepository extends JpaRepository<ReRecord, UUID>, JpaSpecificationExecutor<ReRecord> {

    Optional<ReRecord> findByUniquePropertyIdentifier(String upi);

    boolean existsByUniquePropertyIdentifier(String upi);

    Page<ReRecord> findByIsActiveTrue(Pageable pageable);

    Page<ReRecord> findByDistrictAndIsActiveTrue(String district, Pageable pageable);

    @Query("SELECT r FROM ReRecord r WHERE r.isActive = true AND (:district IS NULL OR r.district = :district)")
    Page<ReRecord> findFiltered(@Param("district") String district, Pageable pageable);
}
