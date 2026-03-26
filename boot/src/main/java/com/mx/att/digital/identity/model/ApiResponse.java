package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

/**
 * Represents the response payload returned by the api operation within the identity orchestration
 * flow.
 * @param <T> is generic
 */
public record ApiResponse<T>(
        @NotBlank String status,
        @NotBlank String message,
        @NotNull T data,
        @NotNull OffsetDateTime timestamp
) {
}