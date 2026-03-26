package com.mx.att.digital.identity.controller;

import com.mx.att.digital.identity.model.*;
import com.mx.att.digital.identity.service.IdentityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller that exposes the identity orchestration endpoints and delegates request
 * processing to the application service layer.
 */
@Tag(name = "Identity Orchestration",
        description = "Endpoints para orquestación de identidad (AT&T MX)")
@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class IdentityController {

    private static final Logger log = LoggerFactory.getLogger(IdentityController.class);


    private final IdentityService service;

    /**
     * Creates the controller with the identity application service.
     *
     * @param service service used to execute identity orchestration operations
     */
    public IdentityController(IdentityService service) {
        this.service = service;
    }

    /**
     * Initializes a new identity orchestration session.
     *
     * @param req request payload used to create the session
     * @return HTTP response containing the session initialization result
     */
    @Operation(
            summary = "Inicializa sesión",
            description = "Crea una sesión de orquestación" +
                    " (por ejemplo, para flujos de verificación).",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Sesión creada",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = SessionInitRequest.class))
    )
    @PostMapping(path = "/session/init", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<SessionInitResponse>>
    sessionInit(@Valid @RequestBody SessionInitRequest req) {
        log.info("Llamada a /session/init req{}", req);
        ApiResponse<SessionInitResponse> response = service.sessionInit(req);
        log.info("response en /session/init res{}", response);
        return ResponseEntity.ok(response);
    }

    /**
     * Validates the MDN or MSISDN associated with the current flow.
     *
     * @param req request payload containing the line information to validate
     * @return HTTP response with the MDN validation result
     */
    @Operation(
            summary = "Valida MDN",
            description = "Valida MSISDN/MDN dentro del flujo de identidad.",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Validación procesada",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = MdnValidateRequest.class))
    )
    @PostMapping(path = "/mdn/validate", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<MdnValidateResponse>>
    mdnValidate(@Valid @RequestBody MdnValidateRequest req) {
        return ResponseEntity.ok(service.mdnValidate(req));
    }

    /**
     * Requests a new OTP for the current identity flow.
     *
     * @param req request payload used to generate the OTP
     * @return HTTP response with the OTP request result
     */
    @Operation(
            summary = "Solicita OTP",
            description = "Genera y envía un OTP al canal configurado.",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "OTP solicitado",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = OtpRequest.class))
    )
    @PostMapping(path = "/otp/request", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<OtpRequestResponse>>
    otpRequest(@Valid @RequestBody OtpRequest req) {
        return ResponseEntity.ok(service.otpRequest(req));
    }

    /**
     * Validates the OTP received from the user.
     *
     * @param req request payload containing the OTP to validate
     * @return HTTP response with the OTP validation result
     */
    @Operation(
            summary = "Valida OTP",
            description = "Valida el código OTP recibido por el usuario.",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "OTP validado",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = OtpValidateRequest.class))
    )
    @PostMapping(path = "/otp/validate", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<OtpValidateResponse>>
    otpValidate(@Valid @RequestBody OtpValidateRequest req) {
        return ResponseEntity.ok(service.otpValidate(req));
    }

    /**
     * Forwards or resends the OTP using the configured channel.
     *
     * @param req request payload describing the OTP forwarding action
     * @return HTTP response with the OTP forwarding result
     */
    @Operation(
            summary = "Reenvía OTP",
            description = "Reenvía el OTP al usuario por el canal configurado.",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "OTP reenviado",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = OtpForwardRequest.class))
    )
    @PostMapping(path = "/otp/forward", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<OtpForwardResponse>>
    otpForward(@Valid @RequestBody OtpForwardRequest req) {
        return ResponseEntity.ok(service.otpForward(req));
    }

    /**
     * Initializes a biometric session for the line flow.
     *
     * @param req wrapped request containing the line session initialization data
     * @return HTTP response with the created line session information
     */
    @Operation(
            summary = "Session Init Lines ",
            description = "Inicializa una nueva sesion biometrica cuaneo el" +
                    " usuario alcanza el portal web de identidad",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Sesion inicializada",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = SessionInitLinesRequest.class))
    )
    @PostMapping(path = "/session/initlines", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<SessionInitLinesResponse>>
    sessionInitLines(@Valid @RequestBody ApiRequest<SessionInitLinesRequest> req) {
        return ResponseEntity.ok(service.sessionInitLines(req));
    }

    /**
     * Starts the authentication web flow.
     *
     * @param req wrapped request containing the authentication initialization payload
     * @return HTTP response with the authentication initialization result
     */
    @Operation(
            summary = "Init Auth",
            description = "Inicializa el Incode webflow para el proceso de autenticación.",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Flujo inicializado",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = InitAuthRequest.class))
    )
    @PostMapping(path = "/initauth", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<InitAuthResponse>>
    initAuth(@Valid @RequestBody ApiRequest<InitAuthRequest> req) {
        return ResponseEntity.ok(service.initAuth(req));
    }

    /**
     * Validates the customer information required by the flow.
     *
     * @param req wrapped request containing the customer data to validate
     * @return HTTP response with the customer validation result
     */
    @Operation(
            summary = "Validate Customer",
            description = "Valida información del cliente.",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Cliente validado",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = ValidateCustomerRequest.class))
    )
    @PostMapping(path = "/validatecustomer", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<ValidateCustomerResponse>> validateCustomer(
            @Valid @RequestBody ApiRequest<ValidateCustomerRequest> req) {
        return ResponseEntity.ok(service.validateCustomer(req));
    }

    /**
     * Processes an approval request for the current flow.
     *
     * @param req wrapped request containing the approval payload
     * @return HTTP response with the approval result
     */
    @Operation(
            summary = "Approval",
            description = "Servicio de aprobación.",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Aprobación procesada",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = ApprovalRequest.class))
    )
    @PostMapping(path = "/approval", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<ApprovalResponse>> approval(
            @Valid @RequestBody ApiRequest<ApprovalRequest> req) {
        return ResponseEntity.ok(service.approvalRequest(req));
    }

    /**
     * Retrieves the current status of a line.
     *
     * @param req wrapped request containing the line status query
     * @return HTTP response with the line status information
     */
    @Operation(
            summary = "Line Status",
            description = "Servicio de status de linea.",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Aprobación procesada",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = ApprovalRequest.class))
    )
    @PostMapping(path = "/linestatus", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ApiResponse<LineResponse>> lineStatus(
            @Valid @RequestBody ApiRequest<LineRequest> req) {
        return ResponseEntity.ok(service.lineStatus(req));
    }

    /**
     * Checks whether the portal is available or currently in maintenance mode.
     *
     * @param req request payload used to query portal availability
     * @return HTTP response with portal availability and maintenance information
     */
    @Operation(
            summary = "Portability Availability",
            description = "Consulta disponibilidad del portal (Portability Availability) y/o" +
                    " muestra banner de mantenimiento.",
            responses = {
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(
                            responseCode = "200",
                            description = "Disponibilidad consultada",
                            content = @Content(schema = @Schema(implementation = ApiResponse.class))
                    ),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "400",
                            description = "Solicitud inválida"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "401",
                            description = "No autorizado"),
                    @io.swagger.v3.oas.annotations.responses.ApiResponse(responseCode = "500",
                            description = "Error interno")
            }
    )
    @io.swagger.v3.oas.annotations.parameters.RequestBody(
            required = true,
            content = @Content(schema = @Schema(implementation = PortabilityAvailabilityRequest.class))
    )
    @PostMapping(path = "/portalavailability", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<PortabilityAvailabilityApiResponse> portabilityAvailability(
            @Valid @RequestBody PortabilityAvailabilityRequest req
    ) {
        log.info("Llamada a /portability/portalavailability req{}", req);
        PortabilityAvailabilityApiResponse response = service.portabilityAvailability(req);
        log.info("response en /portability/portalavailability res{}", response);
        return ResponseEntity.ok(response);
    }

}
