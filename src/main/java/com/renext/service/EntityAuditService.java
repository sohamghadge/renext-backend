package com.renext.service;

import com.renext.model.EntityAuditLog;
import com.renext.repository.EntityAuditLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.ZonedDateTime;
import java.util.HexFormat;
import java.util.List;
import java.util.UUID;

@Service
public class EntityAuditService {

    private static final Logger logger = LoggerFactory.getLogger(EntityAuditService.class);

    @Autowired
    private EntityAuditLogRepository entityAuditLogRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public EntityAuditLog logAction(String entityType, UUID entityId, UUID actorUserId,
                                     String actorUsername, String action, String stateSnapshot, String ipAddress) {
        try {
            String previousHash = entityAuditLogRepository
                    .findTopByEntityTypeAndEntityIdOrderByCreatedAtDesc(entityType, entityId)
                    .map(EntityAuditLog::getCurrentHash)
                    .orElse(null);

            String currentHash = computeHash(previousHash, stateSnapshot != null ? stateSnapshot : action);

            EntityAuditLog log = new EntityAuditLog();
            log.setId(UUID.randomUUID());
            log.setEntityType(entityType);
            log.setEntityId(entityId);
            log.setActorUserId(actorUserId);
            log.setActorUsername(actorUsername);
            log.setAction(action);
            log.setStateSnapshot(stateSnapshot);
            log.setPreviousHash(previousHash);
            log.setCurrentHash(currentHash);
            log.setIpAddress(ipAddress);
            log.setCreatedAt(ZonedDateTime.now());

            return entityAuditLogRepository.save(log);
        } catch (Exception e) {
            logger.error("Failed to create audit log entry for entity {} {}: {}", entityType, entityId, e.getMessage());
            return null;
        }
    }

    @Transactional(readOnly = true)
    public List<EntityAuditLog> getAuditTrail(String entityType, UUID entityId) {
        return entityAuditLogRepository.findByEntityTypeAndEntityIdOrderByCreatedAtAsc(entityType, entityId);
    }

    private String computeHash(String previousHash, String stateSnapshot) {
        try {
            String input = (previousHash != null ? previousHash : "GENESIS") + "|" + stateSnapshot;
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hashBytes);
        } catch (Exception e) {
            logger.error("Failed to compute hash: {}", e.getMessage());
            return UUID.randomUUID().toString().replace("-", "");
        }
    }
}
