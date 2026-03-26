package com.mx.att.digital.identity.model;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MdnValidateResponseTest {

    private static ValidatorFactory factory;
    private static Validator validator;

    @BeforeAll
    static void init() {
        factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @AfterAll
    static void close() {
        if (factory != null) factory.close();
    }

    @Test
    void accessors_ok() {
        MdnValidateResponse data = new MdnValidateResponse(
                "uuid-1", "0", "OK", "1234567890", "PREPAID", "matrixx", true, "ACTIVE", "url"
        );

        assertThat(data.uuid()).isEqualTo("uuid-1");
        assertThat(data.resultCode()).isEqualTo("0");
        assertThat(data.resultDesc()).isEqualTo("OK");
        assertThat(data.msisdn()).isEqualTo("1234567890");
        assertThat(data.customerType()).isEqualTo("PREPAID");
        assertThat(data.platform()).isEqualTo("matrixx");
        assertThat(data.isRegistered()).isTrue();
        assertThat(data.status()).isEqualTo("ACTIVE");
        assertThat(data.onboardingUrl()).isEqualTo("url");
    }

    @Test
    void validation_ok() {
        MdnValidateResponse data = new MdnValidateResponse(
                "uuid-1", "0", "OK", "1234567890", "PREPAID", "matrixx", false, "ACTIVE", "url"
        );
        assertThat(validator.validate(data)).isEmpty();
    }

    @Test
    void isRegistered_null_invalid() {
        MdnValidateResponse data = new MdnValidateResponse(
                "uuid-1", "0", "OK", "1234567890", "PREPAID", "matrixx", null, "ACTIVE", "url"
        );
        assertThat(validator.validate(data))
                .extracting(v -> v.getPropertyPath().toString())
                .contains("isRegistered");
    }
}
