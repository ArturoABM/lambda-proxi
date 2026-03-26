package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

/**
 * Represents the request payload for the session init lines operation within the identity
 * orchestration flow.
 */
public record SessionInitLinesRequest(
        @NotBlank String uuid,
        @NotNull OffsetDateTime timestamp,
        String msisdn
) {
}
