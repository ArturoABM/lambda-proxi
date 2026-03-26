package com.mx.att.digital.identity.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.OffsetDateTime;

/**
 * Represents the response payload returned by the portability availability api operation within
 * the identity orchestration flow.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record PortabilityAvailabilityApiResponse(

        String status,
        Data data,
        Double timestamp

) {
    /**
     * Represents the response payload returned by the portability availability api operation within
     * the identity orchestration flow.
     */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record Data(

            String status,
            String bannerStatus,
            String bannerMsg,
            String message,
            String severity,
            OffsetDateTime maintenanceEndAt

    ) {
    }
}
