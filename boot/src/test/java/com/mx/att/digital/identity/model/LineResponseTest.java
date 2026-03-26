package com.mx.att.digital.identity.model;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LineResponseTest {

    @Test
    void testLineResponseConstructor() {
        // Creamos una instancia del record LineResponse
        LineResponse lineResponse = new LineResponse("uuid-1234", true);

        // Verificamos que los valores estén correctamente asignados
        assertThat(lineResponse.uuid()).isEqualTo("uuid-1234");
        assertThat(lineResponse.eligibleLine()).isTrue();
    }

    @Test
    void testLineResponseNullUuid() {
        // Creamos una instancia con uuid como null
        LineResponse lineResponse = new LineResponse(null, false);

        // Verificamos que uuid es null
        assertThat(lineResponse.uuid()).isNull();
        assertThat(lineResponse.eligibleLine()).isFalse();
    }

    @Test
    void testLineResponseWithEmptyUuid() {
        // Creamos una instancia con uuid como cadena vacía
        LineResponse lineResponse = new LineResponse("", true);

        // Verificamos que uuid está vacío
        assertThat(lineResponse.uuid()).isEmpty();
        assertThat(lineResponse.eligibleLine()).isTrue();
    }

    @Test
    void testLineResponseWithEligibleLineFalse() {
        // Creamos una instancia con eligibleLine como false
        LineResponse lineResponse = new LineResponse("uuid-1234", false);

        // Verificamos que eligibleLine sea false
        assertThat(lineResponse.uuid()).isEqualTo("uuid-1234");
        assertThat(lineResponse.eligibleLine()).isFalse();
    }
}
