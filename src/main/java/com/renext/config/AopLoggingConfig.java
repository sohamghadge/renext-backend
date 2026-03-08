package com.renext.config;

import com.renext.model.User;
import com.renext.repository.UserRepository;
import com.renext.service.SessionLogService;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
public class AopLoggingConfig {

    private static final Logger log = LoggerFactory.getLogger(AopLoggingConfig.class);

    private final SessionLogService sessionLogService;
    private final UserRepository userRepository;

    public AopLoggingConfig(SessionLogService sessionLogService, UserRepository userRepository) {
        this.sessionLogService = sessionLogService;
        this.userRepository = userRepository;
    }

    @Pointcut("within(@org.springframework.web.bind.annotation.RestController *)")
    public void controllerMethods() {}

    @Around("controllerMethods()")
    public Object logControllerCall(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();

        HttpServletRequest request = getCurrentRequest();
        String ipAddress   = extractClientIp(request);
        String userAgent   = request != null ? request.getHeader("User-Agent") : null;
        String method      = request != null ? request.getMethod() : "UNKNOWN";
        String uri         = request != null ? request.getRequestURI() : joinPoint.getSignature().toShortString();
        String action      = method + " " + uri;

        User currentUser = resolveCurrentUser();

        Object result;
        try {
            result = joinPoint.proceed();
            long elapsed = System.currentTimeMillis() - startTime;
            String details = String.format("Completed in %dms", elapsed);
            sessionLogService.logAsync(currentUser, action, ipAddress, userAgent, details);
        } catch (Throwable ex) {
            long elapsed = System.currentTimeMillis() - startTime;
            String details = String.format("Failed after %dms: %s", elapsed, ex.getMessage());
            sessionLogService.logAsync(currentUser, action + " [ERROR]", ipAddress, userAgent, details);
            throw ex;
        }

        return result;
    }

    private HttpServletRequest getCurrentRequest() {
        try {
            ServletRequestAttributes attrs =
                    (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            return attrs != null ? attrs.getRequest() : null;
        } catch (Exception e) {
            return null;
        }
    }

    private String extractClientIp(HttpServletRequest request) {
        if (request == null) return null;
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }

    private User resolveCurrentUser() {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
                String username = auth.getName();
                return userRepository.findByUsername(username).orElse(null);
            }
        } catch (Exception e) {
            log.debug("Could not resolve current user for logging: {}", e.getMessage());
        }
        return null;
    }
}
