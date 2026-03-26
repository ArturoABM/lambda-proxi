package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

/**
 * Represents the request payload for the session init operation within the identity orchestration
 * flow.
 */
public record SessionInitRequest(
        @NotBlank String uuid,
        @NotNull OffsetDateTime timestamp,
        String msisdn,
        @NotBlank String operation
) {
}
