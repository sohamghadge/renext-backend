package com.renext.config;

import com.renext.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Ensures that the seeded admin user has a valid BCrypt-encoded password.
 *
 * The Flyway V2 migration inserts a pre-computed BCrypt hash. If that hash
 * was ever incorrect (e.g. copied from an untrusted source), this initializer
 * detects the mismatch and re-encodes the canonical plaintext password on the
 * very first boot, then never touches the record again.
 *
 * The canonical seed password is "Password".
 */
@Component
public class DataInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    private static final String SEED_USERNAME         = "hari";
    private static final String SEED_PLAINTEXT_PW     = "Password";

    private final UserRepository  userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        userRepository.findByUsername(SEED_USERNAME).ifPresent(user -> {
            if (!passwordEncoder.matches(SEED_PLAINTEXT_PW, user.getPassword())) {
                log.warn("Seed admin password hash mismatch – re-encoding now.");
                user.setPassword(passwordEncoder.encode(SEED_PLAINTEXT_PW));
                userRepository.save(user);
                log.info("Seed admin '{}' password re-encoded successfully.", SEED_USERNAME);
            } else {
                log.info("Seed admin '{}' password hash verified OK.", SEED_USERNAME);
            }
        });
    }
}
