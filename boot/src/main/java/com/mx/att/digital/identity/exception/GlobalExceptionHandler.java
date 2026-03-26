package com.mx.att.digital.identity.exception;

import com.mx.att.digital.identity.model.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.time.OffsetDateTime;

import static com.mx.att.digital.identity.constants.ErrorMessages.*;

/**
 * Global exception handler that normalizes application and framework exceptions into consistent
 * HTTP error responses.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /* ===================== Errores de negocio / cliente (400) ===================== */

    /**
     * Handles business exceptions raised while invoking the orchestrator.
     *
     * @param ex orchestrator client exception with business error details
     * @return HTTP 400 response with a normalized error payload
     */
    @ExceptionHandler(OrchestratorClientException.class)
    public ResponseEntity<ErrorResponse> handleOrchestratorClient(OrchestratorClientException ex) {

        var msg = ex.getMessage() != null && !ex.getMessage().isBlank()
                ? ex.getMessage()
                : BAD_REQUEST;

        var status = ex.status != null && !ex.status.isBlank()
                ? ex.status
                : "ERROR";

        var timestamp = ex.timestamp != null
                ? ex.timestamp
                : OffsetDateTime.now();

        var errorCode = ex.errCode != null && !ex.errCode.isBlank()
                ? ex.errCode
                : "ORCHESTRATOR_CLIENT_ERROR";

        var err = new ErrorResponse(
                status,
                msg,
                false,
                errorCode,
                timestamp
        );

        log.debug("Orchestrator client error: status={}, code={}, msg={}", status, errorCode, msg);
        return build(HttpStatus.BAD_REQUEST, err);
    }

    /* ===================== 404 de recursos estáticos (favicon, etc.) ===================== */

    /**
     * Handles requests for static resources that do not exist.
     *
     * @param ex exception thrown for the missing resource
     * @return HTTP 404 response with a normalized resource-not-found payload
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoResource(NoResourceFoundException ex) {
        // No “ensuciamos” logs con ERROR por favicon
        var msg = ex.getMessage();
        if (msg != null && msg.contains("favicon.ico")) {
            log.debug("Static resource missing: {}", msg);
        } else {
            log.info("Resource not found: {}", msg);
        }
        return build(HttpStatus.NOT_FOUND, RESOURCE_NOT_FOUND, false, "RESOURCE_NOT_FOUND");
    }

    /* ===================== Validación @Valid / Bean Validation ===================== */

    /**
     * Handles bean validation failures produced by {@code @Valid} requests.
     *
     * @param ex validation exception containing field-level errors
     * @return HTTP 400 response with the aggregated validation message
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {

        var errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::formatFieldError)
                .toList();

        var msg = errors.isEmpty() ? VALIDATION_ERROR : String.join("; ", errors);
        log.debug("Validation error: {}", msg);
        return build(HttpStatus.BAD_REQUEST, msg, false, "VALIDATION_ERROR");
    }

    /**
     * Formats a single field validation error into a readable message.
     *
     * @param fe field error provided by Spring validation
     * @return normalized text representation of the validation error
     */
    private String formatFieldError(FieldError fe) {
        var field = fe.getField();
        var code = fe.getCode();
        var rejected = fe.getRejectedValue();
        var defMsg = fe.getDefaultMessage();
        return String.format("%s: %s (rejected=%s, code=%s)", field, defMsg, rejected, code);
    }

    /* ===================== Request mal formados (JSON inválido, tipos, etc.) ===================== */

    /**
     * Handles malformed JSON or unreadable request bodies.
     *
     * @param ex exception triggered while deserializing the request body
     * @return HTTP 400 response indicating malformed JSON
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleNotReadable(HttpMessageNotReadableException ex) {
        log.debug("Malformed JSON: {}", ex.getMessage());
        return build(HttpStatus.BAD_REQUEST, MALFORMED_JSON_ERROR, false, "MALFORMED_JSON");
    }

    /**
     * Handles requests with missing query or form parameters.
     *
     * @param ex exception describing the missing parameter
     * @return HTTP 400 response with the missing-parameter message
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingParam(MissingServletRequestParameterException ex) {
        var msg = String.format(MISSING_PARAMETER_ERROR, ex.getParameterName());
        log.debug(msg);
        return build(HttpStatus.BAD_REQUEST, msg, false, "MISSING_PARAMETER");
    }

    /* ===================== Errores propagados de clientes HTTP (RestTemplate) ===================== */

    /**
     * Handles HTTP errors propagated by downstream HTTP clients.
     *
     * @param ex downstream HTTP exception containing status and response body
     * @return normalized response with the mapped upstream error information
     */
    @ExceptionHandler(HttpStatusCodeException.class)
    public ResponseEntity<ErrorResponse> handleHttpClient(HttpStatusCodeException ex) {

        var status = HttpStatus.resolve(ex.getStatusCode().value());
        var body = ex.getResponseBodyAsString();
        var detail = !body.isBlank() ? body : ex.getMessage();
        var msg = String.format(UPSTREAM_ERROR, ex.getStatusCode().value(), detail);
        var retryable = ex.getStatusCode().is5xxServerError();

        log.warn("HTTP client error. status={}, retryable={}, body={}", ex.getStatusCode(), retryable, body);

        return build(
                status != null ? status : HttpStatus.BAD_GATEWAY,
                msg,
                retryable,
                ex.getStatusCode().is4xxClientError() ? UPSTREAM_4XX_ERROR : UPSTREAM_5XX_ERROR
        );
    }

    /* ===================== Fallback genérico ===================== */

    /**
     * Handles any unexpected exception not matched by a more specific handler.
     *
     * @param ex unexpected exception raised during request processing
     * @return HTTP 500 response with a generic error message
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        log.error("Unexpected error", ex);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, UNEXPECTED_ERROR, false, "UNEXPECTED_ERROR");
    }

    /* ===================== Helpers ===================== */

    /**
     * Builds a response entity from a preconstructed error body.
     *
     * @param httpStatus HTTP status to return
     * @param body       normalized error response body
     * @return response entity containing the provided status and body
     */
    private ResponseEntity<ErrorResponse> build(HttpStatus httpStatus, ErrorResponse body) {
        return ResponseEntity.status(httpStatus).body(body);
    }

    /**
     * Builds a normalized error response from the provided components.
     *
     * @param status    HTTP status to return
     * @param message   message to include in the error payload
     * @param retryable flag indicating whether the caller may retry the operation
     * @param code      functional error code associated with the failure
     * @return response entity containing the generated error response
     */
    private ResponseEntity<ErrorResponse> build(HttpStatus status, String message, boolean retryable, String code) {
        var body = new ErrorResponse(
                status.name(),
                message,
                retryable,
                code,
                OffsetDateTime.now()
        );
        return ResponseEntity.status(status).body(body);
    }
}
