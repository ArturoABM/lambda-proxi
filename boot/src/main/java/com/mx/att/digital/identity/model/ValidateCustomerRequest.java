package com.mx.att.digital.identity.model;

import software.amazon.awssdk.annotations.NotNull;

import java.time.OffsetDateTime;

/**
 * Represents the request payload for the validate customer operation within the identity
 * orchestration flow.
 */
public record ValidateCustomerRequest(
        @NotNull String uuid,
        @NotNull OffsetDateTime timestamp,
        @NotNull String idDoc,
        @NotNull String identificationId,
        @NotNull String sourceSystem
) {

}