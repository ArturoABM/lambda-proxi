package com.mx.att.digital.identity.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Represents the request payload for the init auth operation within the identity orchestration
 * flow.
 */
public record InitAuthRequest(
        @NotBlank String uuid,
        @NotBlank String timestamp,
        @NotBlank String identificationId,
        @NotBlank String initFlowType,
        @NotBlank String customerEmail,
        @NotNull @Valid InitAuthMsisdn msisdn
) {
}