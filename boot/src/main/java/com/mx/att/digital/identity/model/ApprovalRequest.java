package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotNull;

import java.time.OffsetDateTime;

/**
 * Represents the request payload for the approval operation within the identity orchestration
 * flow.
 */
public record ApprovalRequest(
        @NotNull String uuid,
        @NotNull OffsetDateTime timestamp,
        @NotNull String phaseId,
        @NotNull String identificationId,
        @NotNull String ip,
        @NotNull String userAgent
) {
}