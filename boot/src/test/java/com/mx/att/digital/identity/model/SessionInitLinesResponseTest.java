package com.mx.att.digital.identity.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class SessionInitLinesResponseTest {

    private final Validator validator;

    public SessionInitLinesResponseTest() {
        // Configuramos el validador de Hibernate Validator (Jakarta Validation)
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testSessionInitLinesResponseConstructor() {
        // Creamos una instancia del record SessionInitLinesResponse
        SessionInitLinesResponse response = new SessionInitLinesResponse(
                "uuid-1234", // uuid
                "SUCCESS",   // resultCode
                "Success"    // resultDesc
        );

        // Verificamos que los valores hayan sido correctamente asignados
        assertThat(response.uuid()).isEqualTo("uuid-1234");
        assertThat(response.resultCode()).isEqualTo("SUCCESS");
        assertThat(response.resultDesc()).isEqualTo("Success");
    }

    @Test
    void testSessionInitLinesResponseWithNullValues() {
        // Creamos una instancia con valores nulos (violación de @NotBlank)
        SessionInitLinesResponse response = new SessionInitLinesResponse(null, null, null);

        // Validamos el objeto
        Set<ConstraintViolation<SessionInitLinesResponse>> violations = validator.validate(response);

        // Aseguramos que haya violaciones de validación para los tres campos
        assertThat(violations).hasSize(3); // Hay tres campos con @NotBlank
    }

    @Test
    void testSessionInitLinesResponseWithEmptyValues() {
        // Creamos una instancia con valores vacíos (violación de @NotBlank)
        SessionInitLinesResponse response = new SessionInitLinesResponse("", "", "");

        // Validamos el objeto
        Set<ConstraintViolation<SessionInitLinesResponse>> violations = validator.validate(response);

        // Aseguramos que haya violaciones de validación para los tres campos
        assertThat(violations).hasSize(3); // Todos los campos son vacíos, por lo que se espera que haya violaciones
    }

    @Test
    void testSessionInitLinesResponseWithValidValues() {
        // Creamos una instancia válida del objeto
        SessionInitLinesResponse validResponse = new SessionInitLinesResponse(
                "uuid-5678",  // uuid
                "SUCCESS",    // resultCode
                "Success"     // resultDesc
        );

        // Validamos que no haya violaciones de validación
        Set<ConstraintViolation<SessionInitLinesResponse>> violations = validator.validate(validResponse);

        // Aseguramos que no haya violaciones de validación
        assertThat(violations).isEmpty();  // No debe haber violaciones
    }
}
