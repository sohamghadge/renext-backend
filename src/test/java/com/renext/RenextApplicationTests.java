package com.renext;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class RenextApplicationTests {

    @Test
    void contextLoads() {
        // Validates that the Spring application context starts without errors.
    }
}
