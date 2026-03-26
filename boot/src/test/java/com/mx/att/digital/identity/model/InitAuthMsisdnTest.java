package com.mx.att.digital.identity.model;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

class InitAuthMsisdnTest {

    private final Validator validator;

    public InitAuthMsisdnTest() {
        // Configuramos el validador de Hibernate Validator (Jakarta Validation)
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void testInitAuthMsisdnConstructor() {
        // Creamos una instancia válida de InitAuthMsisdn
        InitAuthMsisdn msisdn = new InitAuthMsisdn(
                "lineId123",  // lineId
                "5551234567", // phoneNumber
                "folio123",   // folio
                "brand123",   // brandId
                "type123",    // typeId
                ""
        );

        // Verificamos que los valores hayan sido correctamente asignados
        assertThat(msisdn.lineId()).isEqualTo("lineId123");
        assertThat(msisdn.phoneNumber()).isEqualTo("5551234567");
        assertThat(msisdn.folio()).isEqualTo("folio123");
        assertThat(msisdn.brandId()).isEqualTo("brand123");
        assertThat(msisdn.typeId()).isEqualTo("type123");
    }

    @Test
    void testInitAuthMsisdnWithNullValues() {
        // Creamos una instancia con valores nulos (violación de @NotBlank)
        InitAuthMsisdn msisdn = new InitAuthMsisdn(null, null, null, null, null, null);

        // Validamos el objeto
        Set<ConstraintViolation<InitAuthMsisdn>> violations = validator.validate(msisdn);

        // Aseguramos que haya violaciones de validación para todos los campos
        assertThat(violations).hasSize(5); // Hay 5 campos con @NotBlank
    }

    @Test
    void testInitAuthMsisdnWithEmptyValues() {
        // Creamos una instancia con cadenas vacías (violación de @NotBlank)
        InitAuthMsisdn msisdn = new InitAuthMsisdn("", "", "", "", "", "");

        // Validamos el objeto
        Set<ConstraintViolation<InitAuthMsisdn>> violations = validator.validate(msisdn);

        // Aseguramos que haya violaciones de validación para todos los campos
        assertThat(violations).hasSize(5); // Todos los campos son vacíos, por lo que se espera que haya violaciones
    }

    @Test
    void testInitAuthMsisdnWithValidValues() {
        // Creamos una instancia válida del objeto
        InitAuthMsisdn msisdn = new InitAuthMsisdn(
                "lineId123",  // lineId
                "5551234567", // phoneNumber
                "folio123",   // folio
                "brand123",   // brandId
                "type123",     // typeId
                ""
        );

        // Validamos que no haya violaciones de validación
        Set<ConstraintViolation<InitAuthMsisdn>> violations = validator.validate(msisdn);

        // Aseguramos que no haya violaciones de validación
        assertThat(violations).isEmpty();  // No debe haber violaciones
    }
}
