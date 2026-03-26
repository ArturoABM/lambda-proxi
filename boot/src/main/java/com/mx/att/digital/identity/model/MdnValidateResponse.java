package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Represents the response payload returned by the mdn validate operation within the identity
 * orchestration flow.
 */
public record MdnValidateResponse(
        @NotBlank String uuid,
        @NotBlank String resultCode,
        @NotBlank String resultDesc,
        @NotBlank String msisdn,
        @NotBlank String customerType,
        @NotBlank String platform,
        @NotNull Boolean isRegistered,
        @NotBlank String status,
        @NotBlank String onboardingUrl
) {
}
