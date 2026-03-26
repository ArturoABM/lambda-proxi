package com.mx.att.digital.identity.model;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * Represents the request payload for the portability availability operation within the identity
 * orchestration flow.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PortabilityAvailabilityRequest(
        String operation,
        Request request
) {
    /**
     * Represents the request payload for the portability availability operation within the identity
     * orchestration flow.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record Request(
            String portal
    ) {
    }
}
