package com.mx.att.digital.identity.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LineRequestTest {

    @Test
    void testLineRequestConstructor() {
        // Creamos una instancia del record LineRequest
        LineRequest lineRequest = new LineRequest("uuid-1234", "2026-01-01T12:00:00", "lineId123");

        // Verificamos que los valores sean correctamente asignados
        assertThat(lineRequest.uuid()).isEqualTo("uuid-1234");
        assertThat(lineRequest.timestamp()).isEqualTo("2026-01-01T12:00:00");
        assertThat(lineRequest.lineId()).isEqualTo("lineId123");
    }

    @Test
    void testLineRequestWithNullValues() {
        // Creamos una instancia con valores nulos
        LineRequest lineRequest = new LineRequest(null, null, null);

        // Verificamos que los valores sean nulos
        assertThat(lineRequest.uuid()).isNull();
        assertThat(lineRequest.timestamp()).isNull();
        assertThat(lineRequest.lineId()).isNull();
    }

    @Test
    void testLineRequestWithEmptyValues() {
        // Creamos una instancia con cadenas vacías
        LineRequest lineRequest = new LineRequest("", "", "");

        // Verificamos que los valores sean cadenas vacías
        assertThat(lineRequest.uuid()).isEmpty();
        assertThat(lineRequest.timestamp()).isEmpty();
        assertThat(lineRequest.lineId()).isEmpty();
    }

    @Test
    void testLineRequestWithValidValues() {
        // Creamos una instancia con valores válidos
        LineRequest lineRequest = new LineRequest("uuid-5678", "2026-02-01T08:00:00", "lineId567");

        // Verificamos que los valores sean correctamente asignados
        assertThat(lineRequest.uuid()).isEqualTo("uuid-5678");
        assertThat(lineRequest.timestamp()).isEqualTo("2026-02-01T08:00:00");
        assertThat(lineRequest.lineId()).isEqualTo("lineId567");
    }
}
