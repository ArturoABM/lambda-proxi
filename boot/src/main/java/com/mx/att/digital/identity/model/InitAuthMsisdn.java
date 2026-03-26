package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;

/**
 * Represents the MSISDN-related data used by the init auth model.
 */
public record InitAuthMsisdn(
        @NotBlank String lineId,
        @NotBlank String phoneNumber,
        @NotBlank String folio,
        @NotBlank String brandId,
        @NotBlank String typeId,
        String unlinkReasonCode
) {
}
