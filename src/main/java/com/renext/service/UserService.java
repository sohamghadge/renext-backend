package com.renext.service;

import com.renext.config.RoleHierarchyConfig;
import com.renext.dto.CreateUserRequest;
import com.renext.dto.PagedResponse;
import com.renext.dto.UpdateUserRequest;
import com.renext.dto.UserDto;
import com.renext.exception.BadRequestException;
import com.renext.exception.ConflictException;
import com.renext.exception.ForbiddenException;
import com.renext.exception.ResourceNotFoundException;
import com.renext.model.PrimaryClassification;
import com.renext.model.User;
import com.renext.model.UserType;
import com.renext.repository.UserRepository;
import com.renext.repository.UserSpecification;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.UUID;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public PagedResponse<UserDto> listUsers(UserType userType, PrimaryClassification primaryClassification,
                                            String search, Pageable pageable) {
        Page<User> page = userRepository.findAll(
                UserSpecification.filtered(userType, primaryClassification, search),
                pageable
        );
        Page<UserDto> dtoPage = page.map(UserDto::fromEntity);
        return PagedResponse.from(dtoPage);
    }

    @Transactional(readOnly = true)
    public UserDto getUserById(UUID id) {
        User user = userRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        return UserDto.fromEntity(user);
    }

    @Transactional(readOnly = true)
    public UserDto getCurrentUser() {
        String username = getCurrentUsername();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        return UserDto.fromEntity(user);
    }

    @Transactional
    public UserDto createUser(CreateUserRequest request) {
        UserType actorType = getCurrentUserType();

        if (!RoleHierarchyConfig.canManage(actorType, request.getUserType())) {
            throw new ForbiddenException(
                    String.format("You do not have permission to create users of type '%s'",
                            request.getUserType()));
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ConflictException("Username '" + request.getUsername() + "' is already taken");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email '" + request.getEmail() + "' is already registered");
        }

        UserType targetType = request.getUserType();
        User user = User.builder()
                .name(request.getName())
                .contactNumber(request.getContactNumber())
                .address(request.getAddress())
                .email(request.getEmail())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .userType(targetType)
                .primaryClassification(targetType.getPrimaryClassification())
                .secondaryClassification(targetType.getSecondaryClassification())
                .isActive(true)
                .build();

        User saved = userRepository.save(user);
        log.info("User '{}' created by '{}'", saved.getUsername(), getCurrentUsername());
        return UserDto.fromEntity(saved);
    }

    @Transactional
    public UserDto updateUser(UUID id, UpdateUserRequest request) {
        User user = userRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        UserType actorType = getCurrentUserType();

        if (!RoleHierarchyConfig.canManage(actorType, user.getUserType())) {
            throw new ForbiddenException(
                    String.format("You do not have permission to update users of type '%s'",
                            user.getUserType()));
        }

        if (StringUtils.hasText(request.getName())) {
            user.setName(request.getName());
        }

        if (StringUtils.hasText(request.getContactNumber())) {
            user.setContactNumber(request.getContactNumber());
        }

        if (StringUtils.hasText(request.getAddress())) {
            user.setAddress(request.getAddress());
        }

        if (StringUtils.hasText(request.getEmail())) {
            if (userRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
                throw new ConflictException("Email '" + request.getEmail() + "' is already registered");
            }
            user.setEmail(request.getEmail());
        }

        if (StringUtils.hasText(request.getPassword())) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        User saved = userRepository.save(user);
        log.info("User '{}' updated by '{}'", saved.getUsername(), getCurrentUsername());
        return UserDto.fromEntity(saved);
    }

    @Transactional
    public void deleteUser(UUID id) {
        User user = userRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        UserType actorType = getCurrentUserType();

        if (!RoleHierarchyConfig.canManage(actorType, user.getUserType())) {
            throw new ForbiddenException(
                    String.format("You do not have permission to delete users of type '%s'",
                            user.getUserType()));
        }

        // Prevent self-deletion
        if (user.getUsername().equals(getCurrentUsername())) {
            throw new BadRequestException("You cannot delete your own account");
        }

        user.setIsActive(false);
        userRepository.save(user);
        log.info("User '{}' soft-deleted by '{}'", user.getUsername(), getCurrentUsername());
    }

    // ------------------------------------------------------------------ helpers

    private String getCurrentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated()) {
            throw new ForbiddenException("No authenticated user found");
        }
        return auth.getName();
    }

    private UserType getCurrentUserType() {
        String username = getCurrentUsername();
        User actor = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User", "username", username));
        return actor.getUserType();
    }
}
