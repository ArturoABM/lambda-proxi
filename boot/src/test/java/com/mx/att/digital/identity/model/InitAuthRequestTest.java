package com.mx.att.digital.identity.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.*;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class InitAuthRequestTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void setupValidator() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void closeValidatorFactory() {
        if (factory != null) factory.close();
    }

    private InitAuthRequest validRequest() {
        return new InitAuthRequest(
                "550e8400-e29b-41d4-a716-446655440000",
                "2026-02-20T10:00:00Z",
                "ID123456",
                "LOGIN",
                "customer@mail.com",
                new InitAuthMsisdn(null, "5512345678", null, null, null, null)
        );
    }

    @Nested
    @DisplayName("Validación InitAuthRequest")
    class ValidationTests {


        @Test
        @DisplayName("ERROR cuando uuid es blank")
        void error_when_uuid_blank() {
            InitAuthRequest req = new InitAuthRequest(
                    "   ", "2026-02-20T10:00:00Z", "ID123456", "LOGIN", "customer@mail.com", new InitAuthMsisdn(null, "5512345678", null, null, null, null)

            );

            Set<ConstraintViolation<InitAuthRequest>> violations = validator.validate(req);

            assertThat(violations).isNotEmpty();
            assertThat(violations).anyMatch(v -> v.getPropertyPath().toString().equals("uuid"));
        }

        @Test
        @DisplayName("ERROR cuando timestamp es blank")
        void error_when_timestamp_blank() {
            InitAuthRequest req = new InitAuthRequest(
                    "550e8400-e29b-41d4-a716-446655440000", "", "ID123456", "LOGIN", "customer@mail.com", new InitAuthMsisdn(null, "5512345678", null, null, null, null)

            );

            Set<ConstraintViolation<InitAuthRequest>> violations = validator.validate(req);

            assertThat(violations).isNotEmpty();
            assertThat(violations).anyMatch(v -> v.getPropertyPath().toString().equals("timestamp"));
        }

        @Test
        @DisplayName("ERROR cuando identificationId es blank")
        void error_when_identificationId_blank() {
            InitAuthRequest req = new InitAuthRequest(
                    "550e8400-e29b-41d4-a716-446655440000", "2026-02-20T10:00:00Z", "  ", "LOGIN", "customer@mail.com", new InitAuthMsisdn(null, "5512345678", null, null, null, null)

            );

            Set<ConstraintViolation<InitAuthRequest>> violations = validator.validate(req);

            assertThat(violations).isNotEmpty();
            assertThat(violations).anyMatch(v -> v.getPropertyPath().toString().equals("identificationId"));
        }

        @Test
        @DisplayName("ERROR cuando initFlowType es blank")
        void error_when_initFlowType_blank() {
            InitAuthRequest req = new InitAuthRequest(
                    "550e8400-e29b-41d4-a716-446655440000", "2026-02-20T10:00:00Z", "ID123456", "   ", "customer@mail.com", new InitAuthMsisdn(null, "5512345678", null, null, null, null)

            );

            Set<ConstraintViolation<InitAuthRequest>> violations = validator.validate(req);

            assertThat(violations).isNotEmpty();
            assertThat(violations).anyMatch(v -> v.getPropertyPath().toString().equals("initFlowType"));
        }

        @Test
        @DisplayName("ERROR cuando customerEmail es blank")
        void error_when_customerEmail_blank() {
            InitAuthRequest req = new InitAuthRequest(
                    "550e8400-e29b-41d4-a716-446655440000", "2026-02-20T10:00:00Z", "ID123456", "LOGIN", "   ", new InitAuthMsisdn(null, "5512345678", null, null, null, null)

            );

            Set<ConstraintViolation<InitAuthRequest>> violations = validator.validate(req);

            assertThat(violations).isNotEmpty();
            assertThat(violations).anyMatch(v -> v.getPropertyPath().toString().equals("customerEmail"));
        }

        @Test
        @DisplayName("ERROR cuando msisdn es null (por @NotNull)")
        void error_when_msisdn_null() {
            InitAuthRequest req = new InitAuthRequest(
                    "550e8400-e29b-41d4-a716-446655440000", "2026-02-20T10:00:00Z", "ID123456", "LOGIN", "customer@mail.com", null
            );

            Set<ConstraintViolation<InitAuthRequest>> violations = validator.validate(req);

            assertThat(violations).isNotEmpty();
            assertThat(violations).anyMatch(v -> v.getPropertyPath().toString().equals("msisdn"));
        }
    }

}