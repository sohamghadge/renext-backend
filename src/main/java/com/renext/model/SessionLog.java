package com.renext.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
    name = "session_logs",
    indexes = {
        @Index(name = "idx_session_logs_user_id",   columnList = "user_id"),
        @Index(name = "idx_session_logs_timestamp", columnList = "timestamp"),
        @Index(name = "idx_session_logs_action",    columnList = "action")
    }
)
public class SessionLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = true)
    private User user;

    @Column(name = "action", nullable = false, length = 255)
    private String action;

    @Column(name = "ip_address", length = 100)
    private String ipAddress;

    @Column(name = "user_agent", length = 500)
    private String userAgent;

    @Column(name = "details", columnDefinition = "TEXT")
    private String details;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();

    public SessionLog() {}

    public SessionLog(UUID id, User user, String action, String ipAddress,
                      String userAgent, String details, LocalDateTime timestamp) {
        this.id = id;
        this.user = user;
        this.action = action;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.details = details;
        this.timestamp = timestamp;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getUserAgent() { return userAgent; }
    public void setUserAgent(String userAgent) { this.userAgent = userAgent; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }

    public static SessionLogBuilder builder() { return new SessionLogBuilder(); }

    public static class SessionLogBuilder {
        private UUID id;
        private User user;
        private String action;
        private String ipAddress;
        private String userAgent;
        private String details;
        private LocalDateTime timestamp = LocalDateTime.now();

        public SessionLogBuilder id(UUID id) { this.id = id; return this; }
        public SessionLogBuilder user(User user) { this.user = user; return this; }
        public SessionLogBuilder action(String action) { this.action = action; return this; }
        public SessionLogBuilder ipAddress(String ipAddress) { this.ipAddress = ipAddress; return this; }
        public SessionLogBuilder userAgent(String userAgent) { this.userAgent = userAgent; return this; }
        public SessionLogBuilder details(String details) { this.details = details; return this; }
        public SessionLogBuilder timestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }

        public SessionLog build() {
            return new SessionLog(id, user, action, ipAddress, userAgent, details, timestamp);
        }
    }
}
