package com.renext.service;

import com.renext.dto.*;
import com.renext.exception.ForbiddenException;
import com.renext.exception.ResourceNotFoundException;
import com.renext.model.*;
import com.renext.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class RentalTransactionService {

    private static final Logger log = LoggerFactory.getLogger(RentalTransactionService.class);

    @Autowired private RentalTransactionRecordRepository rentalTransactionRecordRepository;
    @Autowired private RentalPricingRecordRepository rentalPricingRecordRepository;
    @Autowired private BrokeragePricingRecordRepository brokeragePricingRecordRepository;
    @Autowired private ReRecordRepository reRecordRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ApprovalWorkflowService approvalWorkflowService;
    @Autowired private EntityAuditService entityAuditService;

    @Transactional
    public RentalTransactionDto createRentalTransaction(CreateRentalTransactionRequest request) {
        User currentUser = getCurrentUser();

        if (currentUser.getUserType() != UserType.AGENT) {
            throw new ForbiddenException("Only AGENT can initiate rental transactions");
        }

        if (!reRecordRepository.existsById(request.getReRecordId())) {
            throw new ResourceNotFoundException("RE Record", "id", request.getReRecordId());
        }

        RentalPricingRecord rentalPricing = new RentalPricingRecord();
        rentalPricing.setReRecordId(request.getReRecordId());
        rentalPricing.setAmount(request.getRentalAmount());
        rentalPricing.setPeriodUnit(request.getPeriodUnit() != null ? request.getPeriodUnit() : "MONTH");
        rentalPricing.setRecordedAt(ZonedDateTime.now());
        rentalPricing.setCreatedAt(ZonedDateTime.now());
        RentalPricingRecord savedRentalPricing = rentalPricingRecordRepository.save(rentalPricing);

        BrokeragePricingRecord brokeragePricing = new BrokeragePricingRecord();
        brokeragePricing.setReRecordId(request.getReRecordId());
        brokeragePricing.setAmount(request.getBrokerageAmount());
        brokeragePricing.setRecordedAt(ZonedDateTime.now());
        brokeragePricing.setCreatedAt(ZonedDateTime.now());
        BrokeragePricingRecord savedBrokeragePricing = brokeragePricingRecordRepository.save(brokeragePricing);

        RentalTransactionRecord record = new RentalTransactionRecord();
        record.setReRecordId(request.getReRecordId());
        record.setLeaserName(request.getLeaserName());
        record.setLeaserType(request.getLeaserType() != null ? request.getLeaserType() : "OWNER");
        record.setLeaserUserId(request.getLeaserUserId());
        record.setTenantName(request.getTenantName());
        record.setTenantUserId(request.getTenantUserId());
        record.setAgentName(request.getAgentName());
        record.setAgentType(request.getAgentType() != null ? request.getAgentType() : "INDIVIDUAL");
        record.setAgentUserId(request.getAgentUserId());
        record.setRentalPricingId(savedRentalPricing.getId());
        record.setBrokeragePricingId(savedBrokeragePricing.getId());
        record.setRentalTimestamp(ZonedDateTime.now());
        record.setRentalPriceFixedTimestamp(ZonedDateTime.now());
        record.setRentalPriceReference(request.getRentalPriceReference());
        record.setBrokeragePriceFixedTimestamp(ZonedDateTime.now());
        record.setBrokeragePriceReference(request.getBrokeragePriceReference());
        record.setEscrowReferences(request.getEscrowReferences());
        record.setMoneyFlowAuditTrail(request.getMoneyFlowAuditTrail());
        record.setApprovalStatus("DRAFT");
        record.setCreatedByUserId(currentUser.getId());

        RentalTransactionRecord saved = rentalTransactionRecordRepository.save(record);

        Map<String, UUID> specificUsers = new HashMap<>();
        if (request.getLeaserUserId() != null) specificUsers.put("leaser", request.getLeaserUserId());
        if (request.getTenantUserId() != null) specificUsers.put("tenant", request.getTenantUserId());
        specificUsers.put("agent", currentUser.getId());

        approvalWorkflowService.initializeWorkflow("RENTAL_TRANSACTION", saved.getId(), "RENTAL_TRANSACTION", specificUsers);

        entityAuditService.logAction("RENTAL_TRANSACTION", saved.getId(), currentUser.getId(),
                currentUser.getUsername(), "CREATED", saved.getId().toString(), null);

        log.info("Rental transaction '{}' created by '{}'", saved.getId(), currentUser.getUsername());

        RentalTransactionDto dto = RentalTransactionDto.fromEntity(saved);
        dto.setRentalAmount(request.getRentalAmount());
        dto.setBrokerageAmount(request.getBrokerageAmount());
        return dto;
    }

    @Transactional(readOnly = true)
    public RentalTransactionDto getRentalTransaction(UUID id) {
        RentalTransactionRecord record = rentalTransactionRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rental Transaction", "id", id));

        RentalTransactionDto dto = RentalTransactionDto.fromEntity(record);
        if (record.getRentalPricingId() != null) {
            rentalPricingRecordRepository.findById(record.getRentalPricingId())
                    .ifPresent(p -> dto.setRentalAmount(p.getAmount()));
        }
        if (record.getBrokeragePricingId() != null) {
            brokeragePricingRecordRepository.findById(record.getBrokeragePricingId())
                    .ifPresent(p -> dto.setBrokerageAmount(p.getAmount()));
        }
        return dto;
    }

    @Transactional(readOnly = true)
    public PagedResponse<RentalTransactionDto> listRentalTransactions(Pageable pageable, UUID reRecordId) {
        Page<RentalTransactionRecord> page = reRecordId != null
                ? rentalTransactionRecordRepository.findByReRecordId(reRecordId, pageable)
                : rentalTransactionRecordRepository.findAll(pageable);

        return PagedResponse.from(page.map(r -> {
            RentalTransactionDto dto = RentalTransactionDto.fromEntity(r);
            if (r.getRentalPricingId() != null) {
                rentalPricingRecordRepository.findById(r.getRentalPricingId())
                        .ifPresent(p -> dto.setRentalAmount(p.getAmount()));
            }
            if (r.getBrokeragePricingId() != null) {
                brokeragePricingRecordRepository.findById(r.getBrokeragePricingId())
                        .ifPresent(p -> dto.setBrokerageAmount(p.getAmount()));
            }
            return dto;
        }));
    }

    @Transactional
    public void refreshApprovalStatus(UUID id) {
        RentalTransactionRecord record = rentalTransactionRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rental Transaction", "id", id));
        WorkflowStatusResponse workflow = approvalWorkflowService.getWorkflow("RENTAL_TRANSACTION", id);
        record.setApprovalStatus(mapWorkflowStatus(workflow.getOverallStatus()));
        rentalTransactionRecordRepository.save(record);
    }

    private String mapWorkflowStatus(String s) {
        if ("APPROVED".equals(s)) return "APPROVED";
        if ("REJECTED".equals(s)) return "REJECTED";
        if ("IN_REVIEW".equals(s)) return "IN_REVIEW";
        return "DRAFT";
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) throw new ForbiddenException("No authenticated user found");
        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", auth.getName()));
    }
}
