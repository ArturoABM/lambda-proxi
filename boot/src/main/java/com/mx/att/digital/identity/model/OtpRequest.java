package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.OffsetDateTime;

/**
 * Represents the request payload for the otp operation within the identity orchestration flow.
 */
public record OtpRequest(
        @NotBlank String uuid,
        @Pattern(regexp = "\\d{10}") String msisdn,
        @NotNull OffsetDateTime timestamp,
        @NotBlank String token,
        @NotBlank String sourceSystem,
        @NotBlank String operation

) {
}
