package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;

/**
 * Represents the response payload returned by the otp validate operation within the identity
 * orchestration flow.
 */
public record OtpValidateResponse(
        @NotBlank String uuid,
        @NotBlank String resultCode,
        @NotBlank String resultDesc,
        @NotBlank String onboardingUrl
) {
}
