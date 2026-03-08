package com.renext.dto;

import com.renext.model.PrimaryClassification;
import com.renext.model.User;
import com.renext.model.UserType;

import java.time.LocalDateTime;
import java.util.UUID;

public class UserDto {

    private UUID id;
    private String name;
    private String contactNumber;
    private String address;
    private String email;
    private String username;
    private UserType userType;
    private PrimaryClassification primaryClassification;
    private String secondaryClassification;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public UserDto() {}

    public UserDto(UUID id, String name, String contactNumber, String address, String email,
                   String username, UserType userType, PrimaryClassification primaryClassification,
                   String secondaryClassification, Boolean isActive,
                   LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.contactNumber = contactNumber;
        this.address = address;
        this.email = email;
        this.username = username;
        this.userType = userType;
        this.primaryClassification = primaryClassification;
        this.secondaryClassification = secondaryClassification;
        this.isActive = isActive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public UserType getUserType() { return userType; }
    public void setUserType(UserType userType) { this.userType = userType; }

    public PrimaryClassification getPrimaryClassification() { return primaryClassification; }
    public void setPrimaryClassification(PrimaryClassification primaryClassification) {
        this.primaryClassification = primaryClassification;
    }

    public String getSecondaryClassification() { return secondaryClassification; }
    public void setSecondaryClassification(String secondaryClassification) {
        this.secondaryClassification = secondaryClassification;
    }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public static class Builder {
        private UUID id;
        private String name;
        private String contactNumber;
        private String address;
        private String email;
        private String username;
        private UserType userType;
        private PrimaryClassification primaryClassification;
        private String secondaryClassification;
        private Boolean isActive;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public Builder id(UUID id) { this.id = id; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder contactNumber(String contactNumber) { this.contactNumber = contactNumber; return this; }
        public Builder address(String address) { this.address = address; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder username(String username) { this.username = username; return this; }
        public Builder userType(UserType userType) { this.userType = userType; return this; }
        public Builder primaryClassification(PrimaryClassification primaryClassification) {
            this.primaryClassification = primaryClassification; return this;
        }
        public Builder secondaryClassification(String secondaryClassification) {
            this.secondaryClassification = secondaryClassification; return this;
        }
        public Builder isActive(Boolean isActive) { this.isActive = isActive; return this; }
        public Builder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public Builder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public UserDto build() {
            return new UserDto(id, name, contactNumber, address, email, username, userType,
                    primaryClassification, secondaryClassification, isActive, createdAt, updatedAt);
        }
    }

    public static Builder builder() { return new Builder(); }

    public static UserDto fromEntity(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .contactNumber(user.getContactNumber())
                .address(user.getAddress())
                .email(user.getEmail())
                .username(user.getUsername())
                .userType(user.getUserType())
                .primaryClassification(user.getPrimaryClassification())
                .secondaryClassification(user.getSecondaryClassification())
                .isActive(user.getIsActive())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}
