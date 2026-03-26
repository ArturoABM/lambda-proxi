package com.mx.att.digital.identity.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Represents the request payload for the api operation within the identity orchestration flow.
 * @param <T> is generic
 */
public record ApiRequest<T>(
        @NotBlank String operation,
        @NotNull T request
) {
}
