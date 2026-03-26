package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;

/**
 * Represents the response payload returned by the session init lines operation within the
 * identity orchestration flow.
 */
public record SessionInitLinesResponse(
        @NotBlank String uuid,
        @NotBlank String resultCode,
        @NotBlank String resultDesc
) {
}
