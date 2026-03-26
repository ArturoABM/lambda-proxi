package com.mx.att.digital.identity.service.impl;

import com.mx.att.digital.identity.client.OrchestratorClient;
import com.mx.att.digital.identity.exception.OrchestratorClientException;
import com.mx.att.digital.identity.model.*;
import com.mx.att.digital.identity.service.IdentityService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.Objects;


/**
 * Default implementation of {@link IdentityService} that coordinates identity operations through
 * the orchestrator client and applies resilience policies.
 */
@Service
public class IdentityServiceImpl implements IdentityService {

    private static final Logger log = LoggerFactory.getLogger(IdentityServiceImpl.class);

    private final OrchestratorClient client;

    /**
     * Creates the service implementation with the orchestrator client.
     *
     * @param client client used to call the downstream orchestration Lambda functions
     */
    public IdentityServiceImpl(OrchestratorClient client) {
        this.client = client;
    }

    /**
     * Starts a new identity orchestration session.
     *
     * @param req request payload for the session initialization flow
     * @return API response containing the created session information
     */
    @Override
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public ApiResponse<SessionInitResponse> sessionInit(SessionInitRequest req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] sessionInit uuid={}", safe(req == null ? null : req.uuid()));
        }
        ApiResponse<SessionInitResponse> result = client.sessionInit(req);
        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null, "sessionInit returned ERROR", "SESSION_INIT_ERROR");
        return result;
    }

    /**
     * Validates the MDN or MSISDN for the active flow.
     *
     * @param req request payload containing the line data to validate
     * @return API response with the MDN validation result
     */
    @Override
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public ApiResponse<MdnValidateResponse> mdnValidate(MdnValidateRequest req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] mdnValidate uuid={} msisdn={}",
                    safe(req == null ? null : req.uuid()),
                    safe(req == null ? null : req.msisdn()));
        }
        ApiResponse<MdnValidateResponse> result = client.mdnValidate(req);
        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null, "mdnValidate returned ERROR", "MDN_VALIDATE_ERROR");
        return result;
    }

    /**
     * Requests a new OTP from the orchestrator.
     *
     * @param req request payload used to generate the OTP
     * @return API response with the OTP request result
     */
    @Override
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public ApiResponse<OtpRequestResponse> otpRequest(OtpRequest req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] otpRequest uuid={}", safe(req == null ? null : req.uuid()));
        }
        ApiResponse<OtpRequestResponse> result = client.otpRequest(req);
        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null, "otpRequest returned ERROR", "OTP_REQUEST_ERROR");
        return result;
    }

    /**
     * Validates the OTP provided by the user.
     *
     * @param req request payload containing the OTP to validate
     * @return API response with the OTP validation result
     */
    @Override
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public ApiResponse<OtpValidateResponse> otpValidate(OtpValidateRequest req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] otpValidate uuid={}", safe(req == null ? null : req.uuid()));
        }
        ApiResponse<OtpValidateResponse> result = client.otpValidate(req);
        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null, "otpValidate returned ERROR", "OTP_VALIDATE_ERROR");
        return result;
    }

    /**
     * Forwards or resends an OTP through the orchestrator.
     *
     * @param req request payload describing the OTP forwarding operation
     * @return API response with the forwarding result
     */
    @Override
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public ApiResponse<OtpForwardResponse> otpForward(OtpForwardRequest req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] otpForward uuid={}", safe(req == null ? null : req.uuid()));
        }
        ApiResponse<OtpForwardResponse> result = client.otpForward(req);
        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null, "otpForward returned ERROR", "OTP_FORWARD_ERROR");
        return result;
    }

    /**
     * Initializes the biometric line session once the user reaches the portal.
     *
     * @param req wrapped request containing the line session initialization data
     * @return API response with the initialized line session information
     */
    @Override
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public ApiResponse<SessionInitLinesResponse> sessionInitLines(@Valid ApiRequest<SessionInitLinesRequest> req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] sessionInitLines uuid={}", safe(req == null ? null : req.request().uuid()));
        }
        ApiResponse<SessionInitLinesResponse> result = client.sessionInitLines(req);

        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null,
                "sessionInitLines returned ERROR", "SESSION_INIT_LINES_ERROR");

        return result;
    }

    /**
     * Starts the authentication web flow.
     *
     * @param req wrapped request containing the authentication initialization payload
     * @return API response with the authentication initialization result
     */
    @Override
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public ApiResponse<InitAuthResponse> initAuth(@Valid ApiRequest<InitAuthRequest> req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] initAuth uuid={}", safe(req == null ? null : req.request().uuid()));
        }

        ApiResponse<InitAuthResponse> result = client.initAuth(req);

        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null, "initAuth returned ERROR", "INIT_AUTH_ERROR");

        return result;
    }

    /**
     * Retrieves the status of a line.
     *
     * @param req wrapped request containing the line query
     * @return API response with the line status information
     */
    @Override
    public ApiResponse<LineResponse> lineStatus(ApiRequest<LineRequest> req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] lineStatus uuid={}", safe(req == null ? null : req.request().uuid()));
        }

        ApiResponse<LineResponse> result = client.lineStatus(req);

        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null, "lineStatus returned ERROR", "LINE_STATUS_ERROR");

        return result;
    }

    /**
     * Checks portal availability and maintenance information.
     *
     * @param req request payload used to query portal availability
     * @return response with the portal availability status
     */
    @Override
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public PortabilityAvailabilityApiResponse portabilityAvailability(PortabilityAvailabilityRequest req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] portabilityAvailability portal={}",
                    safe(req == null ? null : req.request().portal()));
        }
        PortabilityAvailabilityApiResponse result = client.portabilityAvailability(req);
        throwIfError(
                result != null ? result.status() : null,
                result != null ? "" : null, "portabilityAvailability returned ERROR", "VALIDATE_CUSTOMER_ERROR");
        return result;
    }

    /**
     * Validates the customer information required for the unlink flow.
     *
     * @param req wrapped request containing the customer data to validate
     * @return API response with the customer validation result
     */
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public ApiResponse<ValidateCustomerResponse> validateCustomer(@Valid ApiRequest<ValidateCustomerRequest> req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] validateCustomerRequest uuid={}",
                    safe(req == null ? null : req.request().uuid()));
        }
        ApiResponse<ValidateCustomerResponse> result = client.validateCustomer(req);
        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null,
                "ValidateCustomerData returned ERROR",
                "VALIDATE_CUSTOMER_ERROR");

        return result;
    }

    /**
     * Processes an approval request for the current flow.
     *
     * @param req wrapped request containing the approval payload
     * @return API response with the approval result
     */
    @Override
    @CircuitBreaker(name = "orchestrator")
    @Retry(name = "orchestrator")
    public ApiResponse<ApprovalResponse> approvalRequest(@Valid ApiRequest<ApprovalRequest> req) {
        if (log.isInfoEnabled()) {
            log.info("[IdentityService] approvalRequest uuid={}", safe(req == null ? null : req.request().uuid()));
        }
        var result = client.approval(req);
        throwIfError(
                result != null ? result.status() : null,
                result != null ? result.message() : null,
                "ApprovalRequest returned ERROR", "APPROVAL_ERROR"
        );

        return result;
    }

    /**
     * Throws an {@link OrchestratorClientException} when the returned business status is {@code ERROR}.
     *
     * @param status     business status returned by the orchestrator
     * @param message    business message returned by the orchestrator
     * @param defaultMsg fallback message used when the orchestrator does not provide one
     * @param errorCode  functional error code assigned to the failure
     */
    private void throwIfError(
            String status,
            String message,
            String defaultMsg,
            String errorCode
    ) {

        if ("ERROR".equalsIgnoreCase(status)) {

            String msg = (message != null && !message.isBlank())
                    ? message
                    : defaultMsg;

            String code = (errorCode != null && !errorCode.isBlank())
                    ? errorCode
                    : "ORCHESTRATOR_CLIENT_ERROR";

            OffsetDateTime ts = OffsetDateTime.now();

            throw new OrchestratorClientException(msg, status, code, ts);
        }
    }

    /**
     * Returns a safe string representation for logging purposes.
     *
     * @param v value to convert into a safe loggable string
     * @return the provided value or {@code "-"} when it is null
     */
    private String safe(String v) {
        return Objects.toString(v, "-");
    }
}
