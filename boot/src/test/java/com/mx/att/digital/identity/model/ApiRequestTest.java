package com.mx.att.digital.identity.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.*;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class ApiRequestTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    record DummyPayload(String value) {
    }

    @BeforeAll
    static void setupValidator() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void closeValidatorFactory() {
        if (factory != null) factory.close();
    }

    @Nested
    @DisplayName("Validación de ApiRequest")
    class ValidationTests {

        @Test
        @DisplayName("OK cuando operation es válido y request no es null")
        void ok_when_valid() {
            ApiRequest<DummyPayload> req = new ApiRequest<>("PORTABILITY_AVAILABILITY", new DummyPayload("x"));

            Set<ConstraintViolation<ApiRequest<DummyPayload>>> violations = validator.validate(req);

            assertThat(violations).isEmpty();
        }

        @Test
        @DisplayName("ERROR cuando operation es blank")
        void error_when_operation_blank() {
            ApiRequest<DummyPayload> req = new ApiRequest<>("   ", new DummyPayload("x"));

            Set<ConstraintViolation<ApiRequest<DummyPayload>>> violations = validator.validate(req);

            assertThat(violations).isNotEmpty();
            assertThat(violations)
                    .anyMatch(v -> v.getPropertyPath().toString().equals("operation"));
        }

        @Test
        @DisplayName("ERROR cuando operation es null")
        void error_when_operation_null() {
            ApiRequest<DummyPayload> req = new ApiRequest<>(null, new DummyPayload("x"));

            Set<ConstraintViolation<ApiRequest<DummyPayload>>> violations = validator.validate(req);

            assertThat(violations).isNotEmpty();
            assertThat(violations)
                    .anyMatch(v -> v.getPropertyPath().toString().equals("operation"));
        }

        @Test
        @DisplayName("ERROR cuando request es null")
        void error_when_request_null() {
            ApiRequest<DummyPayload> req = new ApiRequest<>("PORTABILITY_AVAILABILITY", null);

            Set<ConstraintViolation<ApiRequest<DummyPayload>>> violations = validator.validate(req);

            assertThat(violations).isNotEmpty();
            assertThat(violations)
                    .anyMatch(v -> v.getPropertyPath().toString().equals("request"));
        }

        @Test
        @DisplayName("operation con texto (sin trim) pasa; solo falla si es blank")
        void ok_when_operation_has_text() {
            ApiRequest<DummyPayload> req = new ApiRequest<>("  OP  ", new DummyPayload("x"));

            Set<ConstraintViolation<ApiRequest<DummyPayload>>> violations = validator.validate(req);

            assertThat(violations).isEmpty();
        }
    }
}