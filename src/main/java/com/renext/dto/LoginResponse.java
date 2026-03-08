package com.renext.dto;

import com.renext.model.PrimaryClassification;
import com.renext.model.UserType;

import java.util.UUID;

public class LoginResponse {

    private String accessToken;
    private String tokenType;
    private long expiresIn;
    private UUID userId;
    private String username;
    private String name;
    private String email;
    private UserType userType;
    private PrimaryClassification primaryClassification;
    private String secondaryClassification;

    public LoginResponse() {}

    public LoginResponse(String accessToken, String tokenType, long expiresIn, UUID userId,
                         String username, String name, String email, UserType userType,
                         PrimaryClassification primaryClassification, String secondaryClassification) {
        this.accessToken = accessToken;
        this.tokenType = tokenType;
        this.expiresIn = expiresIn;
        this.userId = userId;
        this.username = username;
        this.name = name;
        this.email = email;
        this.userType = userType;
        this.primaryClassification = primaryClassification;
        this.secondaryClassification = secondaryClassification;
    }

    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }

    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }

    public long getExpiresIn() { return expiresIn; }
    public void setExpiresIn(long expiresIn) { this.expiresIn = expiresIn; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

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

    public static class Builder {
        private String accessToken;
        private String tokenType = "Bearer";
        private long expiresIn;
        private UUID userId;
        private String username;
        private String name;
        private String email;
        private UserType userType;
        private PrimaryClassification primaryClassification;
        private String secondaryClassification;

        public Builder accessToken(String accessToken) { this.accessToken = accessToken; return this; }
        public Builder tokenType(String tokenType) { this.tokenType = tokenType; return this; }
        public Builder expiresIn(long expiresIn) { this.expiresIn = expiresIn; return this; }
        public Builder userId(UUID userId) { this.userId = userId; return this; }
        public Builder username(String username) { this.username = username; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder userType(UserType userType) { this.userType = userType; return this; }
        public Builder primaryClassification(PrimaryClassification primaryClassification) {
            this.primaryClassification = primaryClassification; return this;
        }
        public Builder secondaryClassification(String secondaryClassification) {
            this.secondaryClassification = secondaryClassification; return this;
        }

        public LoginResponse build() {
            return new LoginResponse(accessToken, tokenType, expiresIn, userId,
                    username, name, email, userType, primaryClassification, secondaryClassification);
        }
    }

    public static Builder builder() { return new Builder(); }
}
