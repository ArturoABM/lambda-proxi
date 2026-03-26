package com.mx.att.digital.identity.exception;

import java.time.OffsetDateTime;

/**
 * Runtime exception used to represent business or integration errors returned while invoking the
 * downstream orchestrator.
 */
public class OrchestratorClientException extends RuntimeException {

    /**
     *
     *  field error status associated with the exception
     */
    public final String status;
    /**
     *
     *  field error timestamp associated with the exception
     */
    public final OffsetDateTime timestamp;
    /**
     *
     *  field error errCode associated with the exception
     */
    public final String errCode;

    /**
     * Creates an exception with a message only.
     *
     * @param message error description associated with the exception
     */
    public OrchestratorClientException(String message) {
        super(message);
        this.status = null;
        this.timestamp = null;
        this.errCode = null;
    }

    /**
     * Creates an exception with business metadata returned by the orchestrator.
     *
     * @param message   error description associated with the exception
     * @param status    business status returned by the downstream service
     * @param errCode   functional error code associated with the failure
     * @param timestamp timestamp assigned to the failure event
     */
    public OrchestratorClientException(String message, String status, String errCode, OffsetDateTime timestamp) {
        super(message);
        this.status = status;
        this.timestamp = timestamp;
        this.errCode = errCode;
    }

    /**
     * Creates an exception with an underlying cause.
     *
     * @param message error description associated with the exception
     * @param cause   original exception that triggered this error
     */
    public OrchestratorClientException(String message, Throwable cause) {
        super(message, cause);
        this.status = null;
        this.timestamp = null;
        this.errCode = null;
    }
}
