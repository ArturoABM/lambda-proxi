package com.mx.att.digital.identity.service.impl;

import com.mx.att.digital.identity.client.OrchestratorClient;
import com.mx.att.digital.identity.exception.OrchestratorClientException;
import com.mx.att.digital.identity.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

class IdentityServiceImplTest {

    private OrchestratorClient client;
    private IdentityServiceImpl service;

    @BeforeEach
    void setup() {
        client = mock(OrchestratorClient.class);
        service = new IdentityServiceImpl(client);
    }

    @Test
    void sessionInit_delegates_to_client_with_req() {
        SessionInitRequest req = new SessionInitRequest(null, null, null, null);

        ApiResponse<SessionInitResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.sessionInit(req)).thenReturn(expected);

        ApiResponse<SessionInitResponse> out = service.sessionInit(req);

        assertThat(out).isSameAs(expected);
        verify(client).sessionInit(req);
        verifyNoMoreInteractions(client);
    }

    @Test
    void sessionInit_delegates_to_client_with_null_req() {
        ApiResponse<SessionInitResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.sessionInit(null)).thenReturn(expected);

        ApiResponse<SessionInitResponse> out = service.sessionInit(null);

        assertThat(out).isSameAs(expected);
        verify(client).sessionInit(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void mdnValidate_delegates_to_client_with_req() {
        MdnValidateRequest req = new MdnValidateRequest(null, null, null, null, null, null, null);

        ApiResponse<MdnValidateResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.mdnValidate(req)).thenReturn(expected);

        ApiResponse<MdnValidateResponse> out = service.mdnValidate(req);

        assertThat(out).isSameAs(expected);
        verify(client).mdnValidate(req);
        verifyNoMoreInteractions(client);
    }

    @Test
    void mdnValidate_delegates_to_client_with_null_req() {
        ApiResponse<MdnValidateResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.mdnValidate(null)).thenReturn(expected);

        ApiResponse<MdnValidateResponse> out = service.mdnValidate(null);

        assertThat(out).isSameAs(expected);
        verify(client).mdnValidate(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void otpRequest_delegates_to_client_with_req() {
        OtpRequest req = new OtpRequest(null, null, null, null, null, null);

        ApiResponse<OtpRequestResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.otpRequest(req)).thenReturn(expected);

        ApiResponse<OtpRequestResponse> out = service.otpRequest(req);

        assertThat(out).isSameAs(expected);
        verify(client).otpRequest(req);
        verifyNoMoreInteractions(client);
    }

    @Test
    void otpRequest_delegates_to_client_with_null_req() {
        ApiResponse<OtpRequestResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.otpRequest(null)).thenReturn(expected);

        ApiResponse<OtpRequestResponse> out = service.otpRequest(null);

        assertThat(out).isSameAs(expected);
        verify(client).otpRequest(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void otpValidate_delegates_to_client_with_null_req() {
        ApiResponse<OtpValidateResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.otpValidate(null)).thenReturn(expected);

        ApiResponse<OtpValidateResponse> out = service.otpValidate(null);

        assertThat(out).isSameAs(expected);
        verify(client).otpValidate(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void otpForward_delegates_to_client_with_null_req() {
        ApiResponse<OtpForwardResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.otpForward(null)).thenReturn(expected);

        ApiResponse<OtpForwardResponse> out = service.otpForward(null);

        assertThat(out).isSameAs(expected);
        verify(client).otpForward(null);
        verifyNoMoreInteractions(client);
    }


    @Test
    void mdnValidate_whenStatusError_andMessageNull_throwsWithDefaultMessageAndCode() {
        ApiResponse<MdnValidateResponse> error =
                new ApiResponse<>("ERROR", null, null, OffsetDateTime.now());

        when(client.mdnValidate(null)).thenReturn(error);

        assertThatThrownBy(() -> service.mdnValidate(null))
                .isInstanceOf(OrchestratorClientException.class)
                .satisfies(ex -> {
                    OrchestratorClientException oce = (OrchestratorClientException) ex;
                    assertThat(oce.status).isEqualTo("ERROR");
                    assertThat(oce.errCode).isEqualTo("MDN_VALIDATE_ERROR");
                    assertThat(oce.getMessage()).isEqualTo("mdnValidate returned ERROR");
                    assertThat(oce.timestamp).isNotNull();
                });

        verify(client).mdnValidate(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void otpRequest_whenStatusError_andBlankMessage_throwsWithDefaultMessageAndCode() {
        ApiResponse<OtpRequestResponse> error =
                new ApiResponse<>("ERROR", "   ", null, OffsetDateTime.now());

        when(client.otpRequest(null)).thenReturn(error);

        assertThatThrownBy(() -> service.otpRequest(null))
                .isInstanceOf(OrchestratorClientException.class)
                .satisfies(ex -> {
                    OrchestratorClientException oce = (OrchestratorClientException) ex;
                    assertThat(oce.status).isEqualTo("ERROR");
                    assertThat(oce.errCode).isEqualTo("OTP_REQUEST_ERROR");
                    assertThat(oce.getMessage()).isEqualTo("otpRequest returned ERROR");
                    assertThat(oce.timestamp).isNotNull();
                });

        verify(client).otpRequest(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void otpValidate_whenStatusError_throwsWithExpectedCode() {
        ApiResponse<OtpValidateResponse> error =
                new ApiResponse<>("ERROR", null, null, OffsetDateTime.now());

        when(client.otpValidate(null)).thenReturn(error);

        assertThatThrownBy(() -> service.otpValidate(null))
                .isInstanceOf(OrchestratorClientException.class)
                .satisfies(ex -> {
                    OrchestratorClientException oce = (OrchestratorClientException) ex;
                    assertThat(oce.status).isEqualTo("ERROR");
                    assertThat(oce.errCode).isEqualTo("OTP_VALIDATE_ERROR");
                    assertThat(oce.getMessage()).isEqualTo("otpValidate returned ERROR");
                    assertThat(oce.timestamp).isNotNull();
                });

        verify(client).otpValidate(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void otpForward_whenStatusError_throwsWithExpectedCode() {
        ApiResponse<OtpForwardResponse> error =
                new ApiResponse<>("ERROR", null, null, OffsetDateTime.now());

        when(client.otpForward(null)).thenReturn(error);

        assertThatThrownBy(() -> service.otpForward(null))
                .isInstanceOf(OrchestratorClientException.class)
                .satisfies(ex -> {
                    OrchestratorClientException oce = (OrchestratorClientException) ex;
                    assertThat(oce.status).isEqualTo("ERROR");
                    assertThat(oce.errCode).isEqualTo("OTP_FORWARD_ERROR");
                    assertThat(oce.getMessage()).isEqualTo("otpForward returned ERROR");
                    assertThat(oce.timestamp).isNotNull();
                });

        verify(client).otpForward(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void sessionInitLines_delegates_to_client_with_req() {
        SessionInitLinesRequest req = new SessionInitLinesRequest(null, null, null);

        var apiReq = new ApiRequest<>(null, req);

        ApiResponse<SessionInitLinesResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.sessionInitLines(apiReq)).thenReturn(expected);

        ApiResponse<SessionInitLinesResponse> out = service.sessionInitLines(apiReq);

        assertThat(out).isSameAs(expected);
        verify(client).sessionInitLines(apiReq);
        verifyNoMoreInteractions(client);
    }

    @Test
    void sessionInitLines_delegates_to_client_with_null_req() {
        ApiResponse<SessionInitLinesResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.sessionInitLines(null)).thenReturn(expected);

        ApiResponse<SessionInitLinesResponse> out = service.sessionInitLines(null);

        assertThat(out).isSameAs(expected);
        verify(client).sessionInitLines(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void sessionInitLines_whenStatusError_throwsWithExpectedCode() {
        ApiResponse<SessionInitLinesResponse> error =
                new ApiResponse<>("ERROR", null, null, OffsetDateTime.now());

        when(client.sessionInitLines(null)).thenReturn(error);

        assertThatThrownBy(() -> service.sessionInitLines(null))
                .isInstanceOf(OrchestratorClientException.class)
                .satisfies(ex -> {
                    OrchestratorClientException oce = (OrchestratorClientException) ex;
                    assertThat(oce.status).isEqualTo("ERROR");
                    assertThat(oce.errCode).isEqualTo("SESSION_INIT_LINES_ERROR");
                    assertThat(oce.getMessage()).isEqualTo("sessionInitLines returned ERROR");
                    assertThat(oce.timestamp).isNotNull();
                });

        verify(client).sessionInitLines(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void initAuth_delegates_to_client_with_req() {
        InitAuthRequest req = new InitAuthRequest(null, null, null, null, null, null);
        var request = new ApiRequest<InitAuthRequest>(null, req);
        ApiResponse<InitAuthResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.initAuth(request)).thenReturn(expected);

        ApiResponse<InitAuthResponse> out = service.initAuth(request);

        assertThat(out).isSameAs(expected);
        verify(client).initAuth(request);
        verifyNoMoreInteractions(client);
    }

    @Test
    void initAuth_delegates_to_client_with_null_req() {
        ApiResponse<InitAuthResponse> expected =
                new ApiResponse<>("OK", "msg", null, OffsetDateTime.now());

        when(client.initAuth(null)).thenReturn(expected);

        ApiResponse<InitAuthResponse> out = service.initAuth(null);

        assertThat(out).isSameAs(expected);
        verify(client).initAuth(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void initAuth_whenStatusError_throwsWithExpectedCode() {
        ApiResponse<InitAuthResponse> error =
                new ApiResponse<>("ERROR", null, null, OffsetDateTime.now());

        when(client.initAuth(null)).thenReturn(error);

        assertThatThrownBy(() -> service.initAuth(null))
                .isInstanceOf(OrchestratorClientException.class)
                .satisfies(ex -> {
                    OrchestratorClientException oce = (OrchestratorClientException) ex;
                    assertThat(oce.status).isEqualTo("ERROR");
                    assertThat(oce.errCode).isEqualTo("INIT_AUTH_ERROR");
                    assertThat(oce.getMessage()).isEqualTo("initAuth returned ERROR");
                    assertThat(oce.timestamp).isNotNull();
                });

        verify(client).initAuth(null);
        verifyNoMoreInteractions(client);
    }

    @Test
    void portalAvailability_delegates_to_client_with_null_req() {

        OffsetDateTime now = OffsetDateTime.now();
        double epochSeconds = now.toInstant().toEpochMilli() / 1000.0;

        PortabilityAvailabilityApiResponse expected =
                new PortabilityAvailabilityApiResponse("OK", null, epochSeconds);

        when(client.portabilityAvailability(isNull())).thenReturn(expected);

        PortabilityAvailabilityApiResponse out = service.portabilityAvailability(null);

        assertThat(out).isSameAs(expected);

        verify(client).portabilityAvailability(isNull());
        verifyNoMoreInteractions(client);
    }
}
