package com.renext.controller;

import com.renext.dto.*;
import com.renext.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/entities")
public class EntityManagementController {

    @Autowired private SalePricingRecordRepository salePricingRecordRepository;
    @Autowired private RentalPricingRecordRepository rentalPricingRecordRepository;
    @Autowired private BrokeragePricingRecordRepository brokeragePricingRecordRepository;
    @Autowired private OwnershipRecordRepository ownershipRecordRepository;

    @GetMapping("/sale-pricing")
    public ResponseEntity<ApiResponse<PagedResponse<SalePricingRecordDto>>> listSalePricing(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "recordedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, Math.min(size, 100), sort);
        return ResponseEntity.ok(ApiResponse.success(
                PagedResponse.from(salePricingRecordRepository.findAll(pageable).map(SalePricingRecordDto::fromEntity))));
    }

    @GetMapping("/rental-pricing")
    public ResponseEntity<ApiResponse<PagedResponse<RentalPricingRecordDto>>> listRentalPricing(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "recordedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, Math.min(size, 100), sort);
        return ResponseEntity.ok(ApiResponse.success(
                PagedResponse.from(rentalPricingRecordRepository.findAll(pageable).map(RentalPricingRecordDto::fromEntity))));
    }

    @GetMapping("/brokerage-pricing")
    public ResponseEntity<ApiResponse<PagedResponse<BrokeragePricingRecordDto>>> listBrokeragePricing(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "recordedAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, Math.min(size, 100), sort);
        return ResponseEntity.ok(ApiResponse.success(
                PagedResponse.from(brokeragePricingRecordRepository.findAll(pageable).map(BrokeragePricingRecordDto::fromEntity))));
    }

    @GetMapping("/ownership")
    public ResponseEntity<ApiResponse<PagedResponse<OwnershipRecordDto>>> listOwnership(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {

        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, Math.min(size, 100), sort);
        return ResponseEntity.ok(ApiResponse.success(
                PagedResponse.from(ownershipRecordRepository.findAll(pageable).map(OwnershipRecordDto::fromEntity))));
    }
}
