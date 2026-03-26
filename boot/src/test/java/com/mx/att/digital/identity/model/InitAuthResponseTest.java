package com.mx.att.digital.identity.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;


class InitAuthResponseTest {

    private final Validator validator;

    public InitAuthResponseTest() {
        // Setup de Hibernate Validator
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testInitAuthResponseConstructor() {
        // Creamos una instancia del record InitAuthResponse
        InitAuthResponse response = new InitAuthResponse(
                "uuid-1234",     // uuid
                "SUCCESS",       // resultCode
                "Success message", // resultDesc
                "web",           // platform
                "active",        // status
                "http://onboarding.url" // onboardingUrl
        );

        // Verificamos que los campos hayan sido correctamente asignados
        assertThat(response.uuid()).isEqualTo("uuid-1234");
        assertThat(response.resultCode()).isEqualTo("SUCCESS");
        assertThat(response.resultDesc()).isEqualTo("Success message");
        assertThat(response.platform()).isEqualTo("web");
        assertThat(response.status()).isEqualTo("active");
        assertThat(response.onboardingUrl()).isEqualTo("http://onboarding.url");
    }

    @Test
    void testInitAuthResponseValidation() {
        // Caso con validaciones fallidas (por ejemplo, UUID está vacío)
        InitAuthResponse invalidResponse = new InitAuthResponse(
                "",             // uuid vacío (violación de @NotBlank)
                "SUCCESS",      // resultCode
                "Success message", // resultDesc
                "web",          // platform
                "active",       // status
                "http://onboarding.url" // onboardingUrl
        );

        // Validamos el objeto
        Set<ConstraintViolation<InitAuthResponse>> violations = validator.validate(invalidResponse);

        // Aseguramos que hay violaciones de validación para el campo 'uuid'
        assertThat(violations).hasSize(1);
        assertThat(violations.iterator().next().getPropertyPath().toString()).isEqualTo("uuid");
    }

    @Test
    void testInitAuthResponseValidation_success() {
        // Caso con todos los valores válidos
        InitAuthResponse validResponse = new InitAuthResponse(
                "uuid-1234",     // uuid
                "SUCCESS",       // resultCode
                "Success message", // resultDesc
                "web",           // platform
                "active",        // status
                "http://onboarding.url" // onboardingUrl
        );

        // Validamos el objeto
        Set<ConstraintViolation<InitAuthResponse>> violations = validator.validate(validResponse);

        // Aseguramos que no haya violaciones de validación
        assertThat(violations).isEmpty();
    }
}
