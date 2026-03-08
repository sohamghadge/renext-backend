package com.renext.dto;

import com.renext.model.EntityAuditLog;

import java.time.ZonedDateTime;
import java.util.UUID;

public class EntityAuditLogDto {

    private UUID id;
    private String entityType;
    private UUID entityId;
    private UUID actorUserId;
    private String actorUsername;
    private String action;
    private String stateSnapshot;
    private String previousHash;
    private String currentHash;
    private String ipAddress;
    private ZonedDateTime createdAt;

    public EntityAuditLogDto() {}

    public static EntityAuditLogDto fromEntity(EntityAuditLog log) {
        EntityAuditLogDto dto = new EntityAuditLogDto();
        dto.setId(log.getId());
        dto.setEntityType(log.getEntityType());
        dto.setEntityId(log.getEntityId());
        dto.setActorUserId(log.getActorUserId());
        dto.setActorUsername(log.getActorUsername());
        dto.setAction(log.getAction());
        dto.setStateSnapshot(log.getStateSnapshot());
        dto.setPreviousHash(log.getPreviousHash());
        dto.setCurrentHash(log.getCurrentHash());
        dto.setIpAddress(log.getIpAddress());
        dto.setCreatedAt(log.getCreatedAt());
        return dto;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getEntityType() { return entityType; }
    public void setEntityType(String entityType) { this.entityType = entityType; }

    public UUID getEntityId() { return entityId; }
    public void setEntityId(UUID entityId) { this.entityId = entityId; }

    public UUID getActorUserId() { return actorUserId; }
    public void setActorUserId(UUID actorUserId) { this.actorUserId = actorUserId; }

    public String getActorUsername() { return actorUsername; }
    public void setActorUsername(String actorUsername) { this.actorUsername = actorUsername; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getStateSnapshot() { return stateSnapshot; }
    public void setStateSnapshot(String stateSnapshot) { this.stateSnapshot = stateSnapshot; }

    public String getPreviousHash() { return previousHash; }
    public void setPreviousHash(String previousHash) { this.previousHash = previousHash; }

    public String getCurrentHash() { return currentHash; }
    public void setCurrentHash(String currentHash) { this.currentHash = currentHash; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }
}
