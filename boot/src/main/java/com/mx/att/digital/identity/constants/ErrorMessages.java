package com.mx.att.digital.identity.constants;

/**
 * Utility class that centralizes reusable error message constants used across the identity
 * orchestration module.
 */
public class ErrorMessages {
    public static final String LAMBDA_INVOCATION_ERROR = "Error invocando Lambda (op=%s, arn=%s): %s";
    public static final String LAMBDA_PARSE_ERROR = "No se pudo parsear la respuesta de Lambda (op=%s)";
    public static final String BAD_REQUEST = "Bad request";

    /* ===================== 404 de recursos estáticos (favicon, etc.) ===================== */
    public static final String RESOURCE_NOT_FOUND = "Resource not found";

    /* ===================== Validación @Valid / Bean Validation ===================== */
    public static final String VALIDATION_ERROR = "Validation failed";

    /* ===================== Request mal formados (JSON inválido, tipos, etc.) ===================== */
    public static final String MALFORMED_JSON_ERROR = "Malformed JSON request";

    public static final String MISSING_PARAMETER_ERROR = "Missing request parameter: %s";

    /* ===================== Errores propagados de clientes HTTP (RestTemplate) ===================== */
    public static final String UPSTREAM_ERROR = "Upstream error (%d): %s";
    public static final String UPSTREAM_4XX_ERROR = "UPSTREAM_4XX";
    public static final String UPSTREAM_5XX_ERROR = "UPSTREAM_5XX";

    /* ===================== Fallback genérico ===================== */
    public static final String UNEXPECTED_ERROR = "Unexpected error";
}
