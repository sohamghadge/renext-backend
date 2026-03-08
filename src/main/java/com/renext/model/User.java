package com.renext.model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
    name = "users",
    indexes = {
        @Index(name = "idx_users_username",               columnList = "username"),
        @Index(name = "idx_users_email",                  columnList = "email"),
        @Index(name = "idx_users_user_type",              columnList = "user_type"),
        @Index(name = "idx_users_primary_classification", columnList = "primary_classification"),
        @Index(name = "idx_users_is_active",              columnList = "is_active")
    }
)
@EntityListeners(AuditingEntityListener.class)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "contact_number", nullable = false, length = 20)
    private String contactNumber;

    @Column(name = "address", nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(name = "email", nullable = false, unique = true, length = 255)
    private String email;

    @Column(name = "username", nullable = false, unique = true, length = 100)
    private String username;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "user_type", nullable = false)
    private UserType userType;

    @Enumerated(EnumType.STRING)
    @Column(name = "primary_classification", nullable = false)
    private PrimaryClassification primaryClassification;

    @Column(name = "secondary_classification", length = 100)
    private String secondaryClassification;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    public User() {}

    public User(UUID id, String name, String contactNumber, String address, String email,
                String username, String password, UserType userType,
                PrimaryClassification primaryClassification, String secondaryClassification,
                Boolean isActive, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.contactNumber = contactNumber;
        this.address = address;
        this.email = email;
        this.username = username;
        this.password = password;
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

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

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

    public static UserBuilder builder() { return new UserBuilder(); }

    public static class UserBuilder {
        private UUID id;
        private String name;
        private String contactNumber;
        private String address;
        private String email;
        private String username;
        private String password;
        private UserType userType;
        private PrimaryClassification primaryClassification;
        private String secondaryClassification;
        private Boolean isActive = true;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public UserBuilder id(UUID id) { this.id = id; return this; }
        public UserBuilder name(String name) { this.name = name; return this; }
        public UserBuilder contactNumber(String contactNumber) { this.contactNumber = contactNumber; return this; }
        public UserBuilder address(String address) { this.address = address; return this; }
        public UserBuilder email(String email) { this.email = email; return this; }
        public UserBuilder username(String username) { this.username = username; return this; }
        public UserBuilder password(String password) { this.password = password; return this; }
        public UserBuilder userType(UserType userType) { this.userType = userType; return this; }
        public UserBuilder primaryClassification(PrimaryClassification primaryClassification) {
            this.primaryClassification = primaryClassification; return this;
        }
        public UserBuilder secondaryClassification(String secondaryClassification) {
            this.secondaryClassification = secondaryClassification; return this;
        }
        public UserBuilder isActive(Boolean isActive) { this.isActive = isActive; return this; }
        public UserBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public UserBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public User build() {
            return new User(id, name, contactNumber, address, email, username, password,
                    userType, primaryClassification, secondaryClassification,
                    isActive, createdAt, updatedAt);
        }
    }
}
