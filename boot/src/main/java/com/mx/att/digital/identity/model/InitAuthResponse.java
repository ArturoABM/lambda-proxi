package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;

/**
 * Represents the response payload returned by the init auth operation within the identity
 * orchestration flow.
 */
public record InitAuthResponse(
        @NotBlank String uuid,
        @NotBlank String resultCode,
        @NotBlank String resultDesc,
        String platform,
        String status,
        String onboardingUrl
) {
}