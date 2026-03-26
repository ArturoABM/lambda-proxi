package com.mx.att.digital.identity.model;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class PortabilityAvailabilityApiResponseTest {

    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .setSerializationInclusion(JsonInclude.Include.NON_NULL)
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    @Test
    @DisplayName("Should create PortabilityAvailabilityApiResponse correctly")
    void should_create_correctly() {
        OffsetDateTime end = OffsetDateTime.parse("2026-02-16T11:50:00-06:00");

        PortabilityAvailabilityApiResponse.Data data =
                new PortabilityAvailabilityApiResponse.Data(
                        "disabled",
                        "disabled",
                        "",
                        "El portal se encuentra en mantenimiento programado",
                        "Baja",
                        end
                );

        PortabilityAvailabilityApiResponse res =
                new PortabilityAvailabilityApiResponse("SUCCESS", data, 1771264162.648105981);

        assertThat(res.status()).isEqualTo("SUCCESS");
        assertThat(res.timestamp()).isEqualTo(1771264162.648105981);
        assertThat(res.data().status()).isEqualTo("disabled");
        assertThat(res.data().severity()).isEqualTo("Baja");
        assertThat(res.data().maintenanceEndAt()).isEqualTo(end);
    }

    @Test
    @DisplayName("Should serialize timestamp as NUMBER (not string)")
    void should_serialize_timestamp_as_number() throws Exception {
        PortabilityAvailabilityApiResponse res =
                new PortabilityAvailabilityApiResponse(
                        "SUCCESS",
                        new PortabilityAvailabilityApiResponse.Data(
                                "enabled",
                                "disabled",
                                "",
                                null,
                                null,
                                null
                        ),
                        1771264205.513520069
                );

        String json = mapper.writeValueAsString(res);
        JsonNode node = mapper.readTree(json);

        assertThat(node.get("timestamp").isNumber()).isTrue();
        assertThat(node.get("timestamp").asDouble()).isEqualTo(1771264205.513520069);
    }

    @Test
    @DisplayName("@JsonInclude NON_NULL -> should omit null fields inside data")
    void should_omit_null_fields_inside_data() throws Exception {
        PortabilityAvailabilityApiResponse res =
                new PortabilityAvailabilityApiResponse(
                        "SUCCESS",
                        new PortabilityAvailabilityApiResponse.Data(
                                "enabled",
                                null,
                                null,
                                null,
                                null,
                                null
                        ),
                        1771264265.224869910
                );

        String json = mapper.writeValueAsString(res);
        JsonNode root = mapper.readTree(json);
        JsonNode data = root.get("data");

        assertThat(root.get("status").asText()).isEqualTo("SUCCESS");
        assertThat(root.get("timestamp").isNumber()).isTrue();

        // solo debe existir data.status
        assertThat(data.has("status")).isTrue();
        assertThat(data.has("bannerStatus")).isFalse();
        assertThat(data.has("bannerMsg")).isFalse();
        assertThat(data.has("message")).isFalse();
        assertThat(data.has("severity")).isFalse();
        assertThat(data.has("maintenanceEndAt")).isFalse();
    }

    @Test
    @DisplayName("Should deserialize correctly from JSON (maintenanceEndAt as OffsetDateTime)")
    void should_deserialize_correctly() throws Exception {
        String json = """
                {
                  "status": "SUCCESS",
                  "data": {
                    "status": "disabled",
                    "bannerStatus": "disabled",
                    "bannerMsg": "",
                    "message": "El portal se encuentra en mantenimiento programado",
                    "severity": "Baja",
                    "maintenanceEndAt": "2026-02-16T11:50:00-06:00"
                  },
                  "timestamp": 1771264162.648105981
                }
                """;

        PortabilityAvailabilityApiResponse res =
                mapper.readValue(json, PortabilityAvailabilityApiResponse.class);

        assertThat(res.status()).isEqualTo("SUCCESS");
        assertThat(res.timestamp()).isEqualTo(1771264162.648105981);

        assertThat(res.data().status()).isEqualTo("disabled");
        assertThat(res.data().bannerStatus()).isEqualTo("disabled");
        assertThat(res.data().severity()).isEqualTo("Baja");
        assertThat(res.data().maintenanceEndAt())
                .isEqualTo(OffsetDateTime.parse("2026-02-16T11:50:00-06:00"));
    }
}
