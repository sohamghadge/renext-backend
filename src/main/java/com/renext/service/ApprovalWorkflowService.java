package com.renext.service;

import com.renext.dto.ApprovalWorkflowStepDto;
import com.renext.dto.WorkflowStatusResponse;
import com.renext.exception.BadRequestException;
import com.renext.exception.ForbiddenException;
import com.renext.exception.ResourceNotFoundException;
import com.renext.model.ApprovalWorkflowStep;
import com.renext.repository.ApprovalWorkflowStepRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.ZonedDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ApprovalWorkflowService {

    private static final Logger logger = LoggerFactory.getLogger(ApprovalWorkflowService.class);

    @Value("${renext.workflow.hmac-secret:renext-default-hmac-secret-key-2024}")
    private String hmacSecret;

    @Autowired
    private ApprovalWorkflowStepRepository approvalWorkflowStepRepository;

    // Workflow definitions: functionType -> list of [stepNumber, requiredRole, specificUserKey]
    // specificUserKey maps to the key in the specificUsers map passed during initialization
    private static final Map<String, List<Object[]>> WORKFLOW_DEFINITIONS = new LinkedHashMap<>();

    static {
        // RE_REGISTRATION: TAHSILDAR(1), RDO(2), ADDITIONAL_COLLECTOR(3), DISTRICT_COLLECTOR(4), SPECIAL_CHIEF_SECRETARY(5)
        List<Object[]> reRegistration = new ArrayList<>();
        reRegistration.add(new Object[]{1, "TAHSILDAR", null});
        reRegistration.add(new Object[]{2, "RDO", null});
        reRegistration.add(new Object[]{3, "ADDITIONAL_COLLECTOR", null});
        reRegistration.add(new Object[]{4, "DISTRICT_COLLECTOR", null});
        reRegistration.add(new Object[]{5, "SPECIAL_CHIEF_SECRETARY", null});
        WORKFLOW_DEFINITIONS.put("RE_REGISTRATION", reRegistration);

        // SALE_TRANSACTION: OWNER/seller(1), OWNER/buyer(2), TAHSILDAR(3), RDO(4), ADDITIONAL_COLLECTOR(5),
        // DISTRICT_COLLECTOR(6), SPECIAL_CHIEF_SECRETARY(7), AGENT/agent(8)
        List<Object[]> saleTx = new ArrayList<>();
        saleTx.add(new Object[]{1, "OWNER", "seller"});
        saleTx.add(new Object[]{2, "OWNER", "buyer"});
        saleTx.add(new Object[]{3, "TAHSILDAR", null});
        saleTx.add(new Object[]{4, "RDO", null});
        saleTx.add(new Object[]{5, "ADDITIONAL_COLLECTOR", null});
        saleTx.add(new Object[]{6, "DISTRICT_COLLECTOR", null});
        saleTx.add(new Object[]{7, "SPECIAL_CHIEF_SECRETARY", null});
        saleTx.add(new Object[]{8, "AGENT", "agent"});
        WORKFLOW_DEFINITIONS.put("SALE_TRANSACTION", saleTx);

        // RENTAL_TRANSACTION: OWNER/leaser(1), TENANT/tenant(2), TAHSILDAR(3), RDO(4), AGENT/agent(5)
        List<Object[]> rentalTx = new ArrayList<>();
        rentalTx.add(new Object[]{1, "OWNER", "leaser"});
        rentalTx.add(new Object[]{2, "TENANT", "tenant"});
        rentalTx.add(new Object[]{3, "TAHSILDAR", null});
        rentalTx.add(new Object[]{4, "RDO", null});
        rentalTx.add(new Object[]{5, "AGENT", "agent"});
        WORKFLOW_DEFINITIONS.put("RENTAL_TRANSACTION", rentalTx);

        // DEVELOPMENT_PERMIT: OWNER/owner(1), REAL_ESTATE_DEVELOPER/developer(2), TAHSILDAR(3), RDO(4),
        // ADDITIONAL_COLLECTOR(5), DISTRICT_COLLECTOR(6), SPECIAL_CHIEF_SECRETARY(7), CCLA(8), AGENT/agent(9)
        List<Object[]> devPermit = new ArrayList<>();
        devPermit.add(new Object[]{1, "OWNER", "owner"});
        devPermit.add(new Object[]{2, "REAL_ESTATE_DEVELOPER", "developer"});
        devPermit.add(new Object[]{3, "TAHSILDAR", null});
        devPermit.add(new Object[]{4, "RDO", null});
        devPermit.add(new Object[]{5, "ADDITIONAL_COLLECTOR", null});
        devPermit.add(new Object[]{6, "DISTRICT_COLLECTOR", null});
        devPermit.add(new Object[]{7, "SPECIAL_CHIEF_SECRETARY", null});
        devPermit.add(new Object[]{8, "CCLA", null});
        devPermit.add(new Object[]{9, "AGENT", "agent"});
        WORKFLOW_DEFINITIONS.put("DEVELOPMENT_PERMIT", devPermit);

        // DISPUTE_RESOLUTION: TAHSILDAR(1), RDO(2), ADDITIONAL_COLLECTOR(3), DISTRICT_COLLECTOR(4), SPECIAL_CHIEF_SECRETARY(5)
        List<Object[]> disputeRes = new ArrayList<>();
        disputeRes.add(new Object[]{1, "TAHSILDAR", null});
        disputeRes.add(new Object[]{2, "RDO", null});
        disputeRes.add(new Object[]{3, "ADDITIONAL_COLLECTOR", null});
        disputeRes.add(new Object[]{4, "DISTRICT_COLLECTOR", null});
        disputeRes.add(new Object[]{5, "SPECIAL_CHIEF_SECRETARY", null});
        WORKFLOW_DEFINITIONS.put("DISPUTE_RESOLUTION", disputeRes);
    }

    @Transactional
    public void initializeWorkflow(String entityType, UUID entityId, String functionType,
                                    Map<String, UUID> specificUsers) {
        List<Object[]> steps = WORKFLOW_DEFINITIONS.get(functionType);
        if (steps == null) {
            throw new BadRequestException("Unknown function type: " + functionType);
        }

        for (Object[] stepDef : steps) {
            int stepNumber = (Integer) stepDef[0];
            String requiredRole = (String) stepDef[1];
            String specificUserKey = (String) stepDef[2];

            UUID requiredUserId = null;
            if (specificUserKey != null && specificUsers != null) {
                requiredUserId = specificUsers.get(specificUserKey);
            }

            ApprovalWorkflowStep step = ApprovalWorkflowStep.builder()
                    .entityType(entityType)
                    .entityId(entityId)
                    .functionType(functionType)
                    .stepNumber(stepNumber)
                    .requiredRole(requiredRole)
                    .requiredUserId(requiredUserId)
                    .status("PENDING")
                    .createdAt(ZonedDateTime.now())
                    .build();

            approvalWorkflowStepRepository.save(step);
        }

        logger.info("Initialized {} workflow for entity {} {} with {} steps",
                functionType, entityType, entityId, steps.size());
    }

    @Transactional(readOnly = true)
    public WorkflowStatusResponse getWorkflow(String entityType, UUID entityId) {
        List<ApprovalWorkflowStep> steps = approvalWorkflowStepRepository
                .findByEntityTypeAndEntityIdOrderByStepNumberAsc(entityType, entityId);

        if (steps.isEmpty()) {
            return WorkflowStatusResponse.builder()
                    .entityType(entityType)
                    .entityId(entityId)
                    .functionType("UNKNOWN")
                    .currentStep(0)
                    .totalSteps(0)
                    .overallStatus("NO_WORKFLOW")
                    .steps(Collections.emptyList())
                    .build();
        }

        String functionType = steps.get(0).getFunctionType();
        int totalSteps = steps.size();
        long approvedCount = steps.stream().filter(s -> "APPROVED".equals(s.getStatus())).count();
        long rejectedCount = steps.stream().filter(s -> "REJECTED".equals(s.getStatus())).count();

        String overallStatus;
        int currentStep;
        if (rejectedCount > 0) {
            overallStatus = "REJECTED";
            currentStep = steps.stream()
                    .filter(s -> "REJECTED".equals(s.getStatus()))
                    .mapToInt(ApprovalWorkflowStep::getStepNumber)
                    .min()
                    .orElse(0);
        } else if (approvedCount == totalSteps) {
            overallStatus = "APPROVED";
            currentStep = totalSteps;
        } else {
            overallStatus = approvedCount > 0 ? "IN_REVIEW" : "DRAFT";
            currentStep = (int) approvedCount + 1;
        }

        List<ApprovalWorkflowStepDto> stepDtos = steps.stream()
                .map(ApprovalWorkflowStepDto::fromEntity)
                .collect(Collectors.toList());

        return WorkflowStatusResponse.builder()
                .entityType(entityType)
                .entityId(entityId)
                .functionType(functionType)
                .currentStep(currentStep)
                .totalSteps(totalSteps)
                .overallStatus(overallStatus)
                .steps(stepDtos)
                .build();
    }

    @Transactional
    public ApprovalWorkflowStep approveCurrentStep(String entityType, UUID entityId,
                                                    UUID approverUserId, String approverUsername,
                                                    String approverRole, String remarks) {
        ApprovalWorkflowStep currentStep = approvalWorkflowStepRepository
                .findFirstByEntityTypeAndEntityIdAndStatusOrderByStepNumberAsc(entityType, entityId, "PENDING")
                .orElseThrow(() -> new BadRequestException("No pending approval step found for this entity"));

        validateApprover(currentStep, approverUserId, approverRole);

        ZonedDateTime now = ZonedDateTime.now();
        String signature = computeDigitalSignature(entityId, approverUserId, now, currentStep.getStepNumber());

        currentStep.setApproverUserId(approverUserId);
        currentStep.setApproverName(approverUsername);
        currentStep.setStatus("APPROVED");
        currentStep.setDigitalSignature(signature);
        currentStep.setRemarks(remarks);
        currentStep.setSignedAt(now);

        ApprovalWorkflowStep saved = approvalWorkflowStepRepository.save(currentStep);
        logger.info("Step {} approved for entity {} {} by {}", currentStep.getStepNumber(), entityType, entityId, approverUsername);
        return saved;
    }

    @Transactional
    public ApprovalWorkflowStep rejectCurrentStep(String entityType, UUID entityId,
                                                   UUID approverUserId, String approverUsername,
                                                   String approverRole, String remarks) {
        ApprovalWorkflowStep currentStep = approvalWorkflowStepRepository
                .findFirstByEntityTypeAndEntityIdAndStatusOrderByStepNumberAsc(entityType, entityId, "PENDING")
                .orElseThrow(() -> new BadRequestException("No pending approval step found for this entity"));

        validateApprover(currentStep, approverUserId, approverRole);

        ZonedDateTime now = ZonedDateTime.now();
        String signature = computeDigitalSignature(entityId, approverUserId, now, currentStep.getStepNumber());

        currentStep.setApproverUserId(approverUserId);
        currentStep.setApproverName(approverUsername);
        currentStep.setStatus("REJECTED");
        currentStep.setDigitalSignature(signature);
        currentStep.setRemarks(remarks);
        currentStep.setSignedAt(now);

        ApprovalWorkflowStep saved = approvalWorkflowStepRepository.save(currentStep);
        logger.info("Step {} rejected for entity {} {} by {}", currentStep.getStepNumber(), entityType, entityId, approverUsername);
        return saved;
    }

    private void validateApprover(ApprovalWorkflowStep step, UUID approverUserId, String approverRole) {
        boolean roleMatch = step.getRequiredRole() != null && step.getRequiredRole().equals(approverRole);
        boolean userMatch = step.getRequiredUserId() != null && step.getRequiredUserId().equals(approverUserId);

        if (step.getRequiredUserId() != null) {
            // Specific user required: must match userId
            if (!userMatch) {
                throw new ForbiddenException("You are not the required approver for this step");
            }
        } else {
            // Role-based: must match role
            if (!roleMatch) {
                throw new ForbiddenException(
                        String.format("Step requires role '%s' but you have role '%s'",
                                step.getRequiredRole(), approverRole));
            }
        }
    }

    private String computeDigitalSignature(UUID entityId, UUID userId, ZonedDateTime timestamp, int stepNumber) {
        try {
            String data = entityId.toString() + "|" + userId.toString() + "|" + timestamp.toString() + "|" + stepNumber;
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec keySpec = new SecretKeySpec(hmacSecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(keySpec);
            return Base64.getEncoder().encodeToString(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            logger.error("Failed to compute digital signature: {}", e.getMessage());
            return "SIGNATURE_ERROR";
        }
    }
}
