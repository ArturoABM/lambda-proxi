package com.mx.att.digital.identity.client;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mx.att.digital.identity.constants.ErrorMessages;
import com.mx.att.digital.identity.exception.OrchestratorClientException;
import com.mx.att.digital.identity.model.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.lambda.LambdaClient;
import software.amazon.awssdk.services.lambda.model.InvokeRequest;
import software.amazon.awssdk.services.lambda.model.InvokeResponse;
import software.amazon.awssdk.services.lambda.model.LambdaException;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Objects;

/**
 * Client component responsible for invoking the downstream AWS Lambda orchestrator functions and
 * mapping their responses to domain API models.
 */
@Component
public class OrchestratorClient {

    private static final Logger log = LoggerFactory.getLogger(OrchestratorClient.class);


    private final LambdaClient lambda;
    private final ObjectMapper mapper;
    private final String functionArn;
    private final String functionArnUnlink;
    private final String invocationType;
    private final String logType;

    /**
     * Creates the client used to invoke the orchestration Lambda functions.
     *
     * @param lambda            AWS Lambda client used to perform invocations
     * @param mapper            object mapper used to serialize requests and deserialize responses
     * @param functionArn       ARN of the primary orchestration Lambda function
     * @param functionArnUnlink ARN of the Lambda function used for unlink operations
     * @param invocationType    invocation type configured for Lambda requests
     * @param logType           log type requested from the Lambda invocation
     */
    public OrchestratorClient(
            LambdaClient lambda,
            ObjectMapper mapper,
            @Value("${aws.lambda.function-arn}") String functionArn,
            @Value("${aws.lambda.function-arn-unlink}") String functionArnUnlink,
            @Value("${aws.lambda.invocation-type}") String invocationType,
            @Value("${aws.lambda.log-type}") String logType
    ) {
        this.lambda = lambda;
        this.mapper = mapper;
        this.functionArn = Objects.requireNonNull(functionArn, "aws.lambda.function-arn es requerido");
        this.invocationType = invocationType;
        this.logType = logType;
        this.functionArnUnlink = Objects.requireNonNull(functionArnUnlink,
                "aws.lambda.fuction-arn-unlink es requerido");
    }

    /**
     * Invokes the session initialization operation in the orchestrator.
     *
     * @param req request payload for the session initialization flow
     * @return API response containing the created session data
     */
    public ApiResponse<SessionInitResponse> sessionInit(SessionInitRequest req) {
        var api = new ApiRequest<>(req.operation(), req);
        return invoke(req.operation(), api, new TypeReference<>() {
        }, functionArn);
    }

    /**
     * Invokes the MDN validation operation in the orchestrator.
     *
     * @param req request payload containing the line data to validate
     * @return API response with the MDN validation result
     */
    public ApiResponse<MdnValidateResponse> mdnValidate(MdnValidateRequest req) {
        var api = new ApiRequest<>(req.operation(), req);
        return invoke(req.operation(), api, new TypeReference<>() {
        }, functionArn);
    }

    /**
     * Invokes the OTP request operation in the orchestrator.
     *
     * @param req request payload used to generate an OTP
     * @return API response with the OTP request result
     */
    public ApiResponse<OtpRequestResponse> otpRequest(OtpRequest req) {
        var api = new ApiRequest<>(req.operation(), req);
        return invoke(req.operation(), api, new TypeReference<>() {
        }, functionArn);
    }

    /**
     * Invokes the OTP validation operation in the orchestrator.
     *
     * @param req request payload containing the OTP submitted by the user
     * @return API response with the OTP validation outcome
     */
    public ApiResponse<OtpValidateResponse> otpValidate(OtpValidateRequest req) {
        var api = new ApiRequest<>(req.operation(), req);
        return invoke(req.operation(), api, new TypeReference<>() {
        }, functionArn);
    }

    /**
     * Invokes the OTP forwarding operation in the orchestrator.
     *
     * @param req request payload describing the OTP forwarding action
     * @return API response with the forwarding result
     */
    public ApiResponse<OtpForwardResponse> otpForward(OtpForwardRequest req) {
        var api = new ApiRequest<>(req.operation(), req);
        return invoke(req.operation(), api, new TypeReference<>() {
        }, functionArn);
    }

    /**
     * Invokes the customer validation operation for the unlink flow.
     *
     * @param req wrapped request containing the customer data to validate
     * @return API response with the customer validation result
     */
    public ApiResponse<ValidateCustomerResponse> validateCustomer(ApiRequest<ValidateCustomerRequest> req) {
        return invoke(req.operation(), req, new TypeReference<>() {
                }, functionArnUnlink
        );
    }

    /**
     * Invokes the approval operation for the unlink flow.
     *
     * @param req wrapped request containing the approval payload
     * @return API response with the approval result
     */
    public ApiResponse<ApprovalResponse> approval(
            ApiRequest<ApprovalRequest> req) {
        return invoke(req.operation(), req, new TypeReference<>() {
        }, functionArnUnlink);
    }

    /**
     * Invokes the line session initialization operation.
     *
     * @param req wrapped request containing the session initialization data
     * @return API response with the initialized line session information
     */
    public ApiResponse<SessionInitLinesResponse> sessionInitLines(ApiRequest<SessionInitLinesRequest> req) {
        return invoke(req.operation(), req, new TypeReference<>() {
        }, functionArnUnlink);
    }

    /**
     * Invokes the authentication initialization operation.
     *
     * @param req wrapped request containing the authentication initialization payload
     * @return API response with the initialization result
     */
    public ApiResponse<InitAuthResponse> initAuth(ApiRequest<InitAuthRequest> req) {
        return invoke(req.operation(), req, new TypeReference<>() {
        }, functionArnUnlink);
    }

    /**
     * Invokes the line status operation.
     *
     * @param req wrapped request containing the line status query
     * @return API response with the current line status
     */
    public ApiResponse<LineResponse> lineStatus(ApiRequest<LineRequest> req) {
        return invoke(req.operation(), req, new TypeReference<>() {
                }, functionArnUnlink
        );
    }

    /**
     * Invokes the portal availability operation.
     *
     * @param req request payload used to query portal availability information
     * @return response with portal availability and maintenance details
     */
    public PortabilityAvailabilityApiResponse portabilityAvailability(PortabilityAvailabilityRequest req) {
        return invoke(req.operation(), req, new TypeReference<>() {
                }, functionArn
        );
    }

    /**
     * Serializes a request, invokes the configured Lambda function, and parses the response.
     *
     * @param operation   business operation being executed
     * @param requestBody request body to serialize and send to Lambda
     * @param typeRef     target type used to deserialize the response payload
     * @param functionArn ARN of the Lambda function to invoke
     * @param <Q>         request body type
     * @param <R>         response body type
     * @return deserialized Lambda response
     */
    private <Q, R> R invoke(
            String operation,
            Q requestBody,
            TypeReference<R> typeRef, String functionArn
    ) {
        try {
            var json = mapper.writeValueAsString(requestBody);
            var invokeReq = InvokeRequest.builder()
                    .functionName(functionArn)
                    .invocationType(invocationType)
                    .logType(logType)
                    .payload(SdkBytes.fromString(json, StandardCharsets.UTF_8))
                    .build();

            log.debug("[LAMBDA] invoke op={} arn={} itype={} log={}", operation, functionArn, invocationType, logType);

            var resp = lambda.invoke(invokeReq);

            logTailIfPresent(resp);
            throwIfFunctionError(resp, operation);

            var body = extractBodyOrThrow(resp, operation);

            var parsed = mapper.readValue(body, typeRef);
            if (parsed == null) {
                throw new OrchestratorClientException(String.format(ErrorMessages.LAMBDA_PARSE_ERROR, operation));
            }
            return parsed;
        } catch (LambdaException | OrchestratorClientException awsEx) {
            throw awsEx;

        } catch (Exception ex) {
            throw new OrchestratorClientException(
                    String.format(ErrorMessages.LAMBDA_INVOCATION_ERROR, operation, functionArn, ex.getMessage()), ex
            );
        }
    }

    /**
     * Logs the Lambda execution tail when it is returned by AWS.
     *
     * @param resp raw Lambda invocation response
     */
    private void logTailIfPresent(InvokeResponse resp) {
        String logResult = resp.logResult();
        if (logResult != null && !logResult.isEmpty()) {
            String logsDecoded = new String(Base64.getDecoder().decode(logResult), StandardCharsets.UTF_8);
            log.debug("[LAMBDA][logs]\n{}", logsDecoded);
        }
    }

    /**
     * Raises an exception when the Lambda function reports a business or runtime error.
     *
     * @param resp      raw Lambda invocation response
     * @param operation business operation associated with the invocation
     */
    private void throwIfFunctionError(InvokeResponse resp, String operation) {
        String functionError = resp.functionError();
        if (functionError == null || functionError.isEmpty()) return;

        String errPayload = resp.payload() != null ? resp.payload().asUtf8String() : "";
        log.error("[LAMBDA] functionError={} statusCode={} op={} payload={}",
                functionError, resp.statusCode(), operation, errPayload);

        throw new OrchestratorClientException("Lambda function error: " + functionError + " (op=" + operation + ")");
    }

    /**
     * Extracts the response payload body or fails when the Lambda response is empty.
     *
     * @param resp      raw Lambda invocation response
     * @param operation business operation associated with the invocation
     * @return non-empty payload body as UTF-8 text
     */
    private String extractBodyOrThrow(InvokeResponse resp, String operation) {
        String body = resp.payload() != null ? resp.payload().asUtf8String() : null;
        if (body == null || body.isBlank()) {
            log.error("[LAMBDA] Respuesta vacía op={} statusCode={}", operation, resp.statusCode());
            throw new OrchestratorClientException("Respuesta vacía de Lambda (op=" + operation + ")");
        }
        return body;
    }
}
