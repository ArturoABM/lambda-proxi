package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;

/**
 * Represents the response payload returned by the otp forward operation within the identity
 * orchestration flow.
 */
public record OtpForwardResponse(
        @NotBlank String uuid,
        @NotBlank String resultCode,
        @NotBlank String resultDesc
) {
}
