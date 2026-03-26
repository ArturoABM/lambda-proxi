package com.mx.att.digital.identity.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PortabilityAvailabilityRequestTest {

    private final ObjectMapper mapper = new ObjectMapper()
            .setSerializationInclusion(JsonInclude.Include.NON_NULL);

    @Test
    void shouldCreateRequestCorrectly() {
        PortabilityAvailabilityRequest.Request inner =
                new PortabilityAvailabilityRequest.Request("vinculatulinea");

        PortabilityAvailabilityRequest request =
                new PortabilityAvailabilityRequest("portalAvailability", inner);

        assertEquals("portalAvailability", request.operation());
        assertEquals("vinculatulinea", request.request().portal());
    }

    @Test
    void shouldSerializeToJsonCorrectly() throws Exception {
        PortabilityAvailabilityRequest request =
                new PortabilityAvailabilityRequest(
                        "portalAvailability",
                        new PortabilityAvailabilityRequest.Request("vinculatulinea")
                );

        String json = mapper.writeValueAsString(request);

        assertTrue(json.contains("\"operation\":\"portalAvailability\""));
        assertTrue(json.contains("\"portal\":\"vinculatulinea\""));
    }

    @Test
    void shouldDeserializeFromJsonCorrectly() throws Exception {
        String json = """
                {
                  "operation": "portalAvailability",
                  "request": {
                    "portal": "vinculatulinea"
                  }
                }
                """;

        PortabilityAvailabilityRequest request =
                mapper.readValue(json, PortabilityAvailabilityRequest.class);

        assertEquals("portalAvailability", request.operation());
        assertEquals("vinculatulinea", request.request().portal());
    }

    @Test
    void shouldNotSerializeNullFields() throws Exception {
        PortabilityAvailabilityRequest request =
                new PortabilityAvailabilityRequest("portalAvailability", null);

        String json = mapper.writeValueAsString(request);

        assertFalse(json.contains("request"));
    }
}
