package com.renext.service;

import com.renext.dto.LoginRequest;
import com.renext.dto.LoginResponse;
import com.renext.exception.UnauthorizedException;
import com.renext.model.User;
import com.renext.repository.UserRepository;
import com.renext.security.JwtTokenProvider;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthService.class);

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserRepository userRepository;
    private final SessionLogService sessionLogService;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtTokenProvider jwtTokenProvider,
                       UserRepository userRepository,
                       SessionLogService sessionLogService) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userRepository = userRepository;
        this.sessionLogService = sessionLogService;
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request, HttpServletRequest httpRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtTokenProvider.generateToken(authentication);

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new UnauthorizedException("User not found"));

        String ipAddress = extractClientIp(httpRequest);
        String userAgent = httpRequest.getHeader("User-Agent");

        sessionLogService.persistLog(
                user,
                "LOGIN",
                ipAddress,
                userAgent,
                "User logged in successfully"
        );

        log.info("User '{}' logged in from IP '{}'", user.getUsername(), ipAddress);

        return LoginResponse.builder()
                .accessToken(token)
                .tokenType("Bearer")
                .expiresIn(jwtTokenProvider.getExpirationMs())
                .userId(user.getId())
                .username(user.getUsername())
                .name(user.getName())
                .email(user.getEmail())
                .userType(user.getUserType())
                .primaryClassification(user.getPrimaryClassification())
                .secondaryClassification(user.getSecondaryClassification())
                .build();
    }

    @Transactional
    public void logout(String username, HttpServletRequest httpRequest) {
        User user = userRepository.findByUsername(username).orElse(null);

        String ipAddress = extractClientIp(httpRequest);
        String userAgent = httpRequest.getHeader("User-Agent");

        sessionLogService.persistLog(
                user,
                "LOGOUT",
                ipAddress,
                userAgent,
                "User logged out"
        );

        SecurityContextHolder.clearContext();
        log.info("User '{}' logged out", username);
    }

    private String extractClientIp(HttpServletRequest request) {
        String forwarded = request.getHeader("X-Forwarded-For");
        if (forwarded != null && !forwarded.isBlank()) {
            return forwarded.split(",")[0].trim();
        }
        return request.getRemoteAddr();
    }
}
