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
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SaleTransactionService {

    private static final Logger log = LoggerFactory.getLogger(SaleTransactionService.class);

    @Autowired private SaleTransactionRecordRepository saleTransactionRecordRepository;
    @Autowired private SalePricingRecordRepository salePricingRecordRepository;
    @Autowired private BrokeragePricingRecordRepository brokeragePricingRecordRepository;
    @Autowired private ReRecordRepository reRecordRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private ApprovalWorkflowService approvalWorkflowService;
    @Autowired private EntityAuditService entityAuditService;

    @Transactional
    public SaleTransactionDto createSaleTransaction(CreateSaleTransactionRequest request) {
        User currentUser = getCurrentUser();

        if (currentUser.getUserType() != UserType.AGENT) {
            throw new ForbiddenException("Only AGENT can initiate sale transactions");
        }

        if (!reRecordRepository.existsById(request.getReRecordId())) {
            throw new ResourceNotFoundException("RE Record", "id", request.getReRecordId());
        }

        SalePricingRecord salePricing = new SalePricingRecord();
        salePricing.setReRecordId(request.getReRecordId());
        salePricing.setAmount(request.getSaleAmount());
        salePricing.setRecordedAt(ZonedDateTime.now());
        salePricing.setCreatedAt(ZonedDateTime.now());
        SalePricingRecord savedSalePricing = salePricingRecordRepository.save(salePricing);

        BrokeragePricingRecord brokeragePricing = new BrokeragePricingRecord();
        brokeragePricing.setReRecordId(request.getReRecordId());
        brokeragePricing.setAmount(request.getBrokerageAmount());
        brokeragePricing.setRecordedAt(ZonedDateTime.now());
        brokeragePricing.setCreatedAt(ZonedDateTime.now());
        BrokeragePricingRecord savedBrokeragePricing = brokeragePricingRecordRepository.save(brokeragePricing);

        SaleTransactionRecord record = new SaleTransactionRecord();
        record.setReRecordId(request.getReRecordId());
        record.setSellerName(request.getSellerName());
        record.setSellerType(request.getSellerType() != null ? request.getSellerType() : "OWNER");
        record.setSellerUserId(request.getSellerUserId());
        record.setBuyerName(request.getBuyerName());
        record.setBuyerUserId(request.getBuyerUserId());
        record.setAgentName(request.getAgentName());
        record.setAgentType(request.getAgentType() != null ? request.getAgentType() : "INDIVIDUAL");
        record.setAgentUserId(request.getAgentUserId());
        record.setSalePricingId(savedSalePricing.getId());
        record.setBrokeragePricingId(savedBrokeragePricing.getId());
        record.setSaleTimestamp(ZonedDateTime.now());
        record.setSalePriceFixedTimestamp(ZonedDateTime.now());
        record.setSalePriceReference(request.getSalePriceReference());
        record.setBrokeragePriceFixedTimestamp(ZonedDateTime.now());
        record.setBrokeragePriceReference(request.getBrokeragePriceReference());
        record.setEscrowReferences(request.getEscrowReferences());
        record.setMoneyFlowAuditTrail(request.getMoneyFlowAuditTrail());
        record.setApprovalStatus("DRAFT");
        record.setCreatedByUserId(currentUser.getId());

        SaleTransactionRecord saved = saleTransactionRecordRepository.save(record);

        Map<String, UUID> specificUsers = new HashMap<>();
        if (request.getSellerUserId() != null) specificUsers.put("seller", request.getSellerUserId());
        if (request.getBuyerUserId() != null) specificUsers.put("buyer", request.getBuyerUserId());
        specificUsers.put("agent", currentUser.getId());

        approvalWorkflowService.initializeWorkflow("SALE_TRANSACTION", saved.getId(), "SALE_TRANSACTION", specificUsers);

        entityAuditService.logAction("SALE_TRANSACTION", saved.getId(), currentUser.getId(),
                currentUser.getUsername(), "CREATED", saved.getId().toString(), null);

        log.info("Sale transaction '{}' created by '{}'", saved.getId(), currentUser.getUsername());

        SaleTransactionDto dto = SaleTransactionDto.fromEntity(saved);
        dto.setSaleAmount(request.getSaleAmount());
        dto.setBrokerageAmount(request.getBrokerageAmount());
        return dto;
    }

    @Transactional(readOnly = true)
    public SaleTransactionDto getSaleTransaction(UUID id) {
        SaleTransactionRecord record = saleTransactionRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sale Transaction", "id", id));

        SaleTransactionDto dto = SaleTransactionDto.fromEntity(record);

        if (record.getSalePricingId() != null) {
            salePricingRecordRepository.findById(record.getSalePricingId())
                    .ifPresent(p -> dto.setSaleAmount(p.getAmount()));
        }
        if (record.getBrokeragePricingId() != null) {
            brokeragePricingRecordRepository.findById(record.getBrokeragePricingId())
                    .ifPresent(p -> dto.setBrokerageAmount(p.getAmount()));
        }
        return dto;
    }

    @Transactional(readOnly = true)
    public PagedResponse<SaleTransactionDto> listSaleTransactions(Pageable pageable, UUID reRecordId) {
        Page<SaleTransactionRecord> page = reRecordId != null
                ? saleTransactionRecordRepository.findByReRecordId(reRecordId, pageable)
                : saleTransactionRecordRepository.findAll(pageable);

        Page<SaleTransactionDto> dtoPage = page.map(r -> {
            SaleTransactionDto dto = SaleTransactionDto.fromEntity(r);
            if (r.getSalePricingId() != null) {
                salePricingRecordRepository.findById(r.getSalePricingId())
                        .ifPresent(p -> dto.setSaleAmount(p.getAmount()));
            }
            if (r.getBrokeragePricingId() != null) {
                brokeragePricingRecordRepository.findById(r.getBrokeragePricingId())
                        .ifPresent(p -> dto.setBrokerageAmount(p.getAmount()));
            }
            return dto;
        });
        return PagedResponse.from(dtoPage);
    }

    @Transactional
    public void refreshApprovalStatus(UUID id) {
        SaleTransactionRecord record = saleTransactionRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sale Transaction", "id", id));
        WorkflowStatusResponse workflow = approvalWorkflowService.getWorkflow("SALE_TRANSACTION", id);
        record.setApprovalStatus(mapWorkflowStatus(workflow.getOverallStatus()));
        saleTransactionRecordRepository.save(record);
    }

    private String mapWorkflowStatus(String overallStatus) {
        if ("APPROVED".equals(overallStatus)) return "APPROVED";
        if ("REJECTED".equals(overallStatus)) return "REJECTED";
        if ("IN_REVIEW".equals(overallStatus)) return "IN_REVIEW";
        return "DRAFT";
    }

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new ForbiddenException("No authenticated user found");
        }
        return userRepository.findByUsername(auth.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", auth.getName()));
    }
}
