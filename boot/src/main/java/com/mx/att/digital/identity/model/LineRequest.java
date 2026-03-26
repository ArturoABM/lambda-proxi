package com.mx.att.digital.identity.model;

/**
 * Represents the request payload for the line operation within the identity orchestration flow.
 */
public record LineRequest(
        String uuid,
        String timestamp,
        String lineId
) {
}

