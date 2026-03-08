package com.renext.service;

import com.renext.model.SessionLog;
import com.renext.model.User;
import com.renext.repository.SessionLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@EnableAsync
public class SessionLogService {

    private static final Logger log = LoggerFactory.getLogger(SessionLogService.class);

    private final SessionLogRepository sessionLogRepository;

    public SessionLogService(SessionLogRepository sessionLogRepository) {
        this.sessionLogRepository = sessionLogRepository;
    }

    /**
     * Persists a session log entry synchronously.
     * Use this when you need the log written before the response is returned (e.g., auth events).
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public SessionLog persistLog(User user, String action, String ipAddress,
                                  String userAgent, String details) {
        SessionLog entry = SessionLog.builder()
                .user(user)
                .action(action)
                .ipAddress(ipAddress)
                .userAgent(userAgent)
                .details(details)
                .timestamp(LocalDateTime.now())
                .build();
        return sessionLogRepository.save(entry);
    }

    /**
     * Persists a session log entry asynchronously in a new transaction.
     * Used by the AOP interceptor so logging failures never affect the main request.
     */
    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void logAsync(User user, String action, String ipAddress,
                         String userAgent, String details) {
        try {
            persistLog(user, action, ipAddress, userAgent, details);
        } catch (Exception e) {
            log.error("Failed to persist session log for action '{}': {}", action, e.getMessage());
        }
    }
}
