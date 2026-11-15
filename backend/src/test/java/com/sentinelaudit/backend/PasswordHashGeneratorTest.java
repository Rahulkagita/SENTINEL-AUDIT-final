package com.sentinelaudit.backend;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

class PasswordHashGeneratorTest {

    @Test
    void generatePasswordHash() {
        String password = "Mahi@123";

        String hash = new BCryptPasswordEncoder().encode(password);

        System.out.println("Generated BCrypt hash: " + hash);
    }
}