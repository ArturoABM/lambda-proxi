package com.mx.att.digital.identity.service;

import com.mx.att.digital.identity.model.*;
import jakarta.validation.Valid;

/**
 * Application service contract that defines the identity orchestration operations exposed by the
 * module.
 */
public interface IdentityService {

    /**
     * Starts an identity orchestration session.
     *
     * @param req request payload for the session initialization flow
     * @return API response containing the created session information
     */
    ApiResponse<SessionInitResponse> sessionInit(SessionInitRequest req);

    /**
     * Validates the MDN or MSISDN provided by the user.
     *
     * @param req request payload containing the line information to validate
     * @return API response with the validation result
     */
    ApiResponse<MdnValidateResponse> mdnValidate(MdnValidateRequest req);

    /**
     * Requests a new OTP for the active flow.
     *
     * @param req request payload used to generate and send the OTP
     * @return API response with the OTP request outcome
     */
    ApiResponse<OtpRequestResponse> otpRequest(OtpRequest req);

    /**
     * Validates the OTP submitted by the user.
     *
     * @param req request payload containing the OTP to validate
     * @return API response with the OTP validation result
     */
    ApiResponse<OtpValidateResponse> otpValidate(OtpValidateRequest req);

    /**
     * Forwards or resends an OTP through the configured channel.
     *
     * @param req request payload describing the OTP forwarding operation
     * @return API response with the forwarding result
     */
    ApiResponse<OtpForwardResponse> otpForward(OtpForwardRequest req);

    /**
     * Validates customer information for the unlink flow.
     *
     * @param req wrapper request containing the customer data to validate
     * @return API response with the customer validation result
     */
    ApiResponse<ValidateCustomerResponse> validateCustomer(@Valid ApiRequest<ValidateCustomerRequest> req);

    /**
     * Processes an approval request.
     *
     * @param req wrapper request containing the approval data
     * @return API response with the approval result
     */
    ApiResponse<ApprovalResponse> approvalRequest(@Valid ApiRequest<ApprovalRequest> req);

    /**
     * Initializes the biometric session when the user reaches the identity portal.
     *
     * @param req wrapper request containing the line initialization data
     * @return API response with the initialized session details
     */
    ApiResponse<SessionInitLinesResponse> sessionInitLines(@Valid ApiRequest<SessionInitLinesRequest> req);

    /**
     * Starts the authentication web flow.
     *
     * @param req wrapper request containing the authentication initialization payload
     * @return API response with the initialization result
     */
    ApiResponse<InitAuthResponse> initAuth(@Valid ApiRequest<InitAuthRequest> req);

    /**
     * Retrieves the current status of a line.
     *
     * @param req wrapper request containing the line to query
     * @return API response with the line status information
     */
    ApiResponse<LineResponse> lineStatus(@Valid ApiRequest<LineRequest> req);

    /**
     * Checks portal availability and maintenance information.
     *
     * @param req request payload for the portal availability query
     * @return response with the portal availability status
     */
    PortabilityAvailabilityApiResponse portabilityAvailability(@Valid PortabilityAvailabilityRequest req);
}
