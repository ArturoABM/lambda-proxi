package com.mx.att.digital.identity.model;

/**
 * Represents the response payload returned by the line operation within the identity
 * orchestration flow.
 */
public record LineResponse(
        String uuid,
        boolean eligibleLine
) {
}
