package com.mx.att.digital.identity;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Bootstraps the Identity Orchestration Spring Boot application and enables component scanning
 * for the identity module.
 */
@SpringBootApplication
public class IdentityOrchestrationWebApplication {

    /**
     * Starts the Spring Boot application.
     *
     * @param args command-line arguments received during application startup
     */
    public static void main(String[] args) {
        SpringApplication.run(IdentityOrchestrationWebApplication.class, args);
    }
}
