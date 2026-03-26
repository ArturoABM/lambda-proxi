// =======================
// ValidateCustomerData
// =======================
package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/**
 * Represents the response payload returned by the validate customer operation within the identity
 * orchestration flow.
 */
public record ValidateCustomerResponse(
        @NotBlank String uuid,
        @NotBlank String resultCode,
        @NotBlank String resultDesc,
        Long countLines,
        @NotNull CustomerInfo customerInfo
) {
    /**
     * Represents the response payload returned by the validate customer operation within the identity
     * orchestration flow.
     */
    public record CustomerInfo(@NotNull List<AssociatedLine> associatedLines
    ) {
    }
    /**
     * Represents the response payload returned by the validate customer operation within the identity
     * orchestration flow.
     */
    public record AssociatedLine(@NotBlank String lineId,
                                 @NotBlank String phoneNumber,
                                 @NotBlank String folio,
                                 @NotBlank String brandId,
                                 @NotBlank String typeId

    ) {
    }
}