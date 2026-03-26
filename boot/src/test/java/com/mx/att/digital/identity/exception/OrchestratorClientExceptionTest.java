package com.mx.att.digital.identity.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.*;

class OrchestratorClientExceptionTest {

    @Nested
    @DisplayName("Constructor con solo message")
    class MessageOnlyConstructor {

        @Test
        @DisplayName("Debe asignar mensaje y dejar campos adicionales en null")
        void should_set_message_and_null_fields() {
            OrchestratorClientException ex =
                    new OrchestratorClientException("Error occurred");

            assertEquals("Error occurred", ex.getMessage());
            assertNull(ex.status);
            assertNull(ex.errCode);
            assertNull(ex.timestamp);
            assertNull(ex.getCause());
        }
    }

    @Nested
    @DisplayName("Constructor completo")
    class FullConstructor {

        @Test
        @DisplayName("Debe asignar todos los campos correctamente")
        void should_set_all_fields() {
            OffsetDateTime now = OffsetDateTime.now();

            OrchestratorClientException ex =
                    new OrchestratorClientException(
                            "Full error",
                            "ERROR",
                            "ERR_001",
                            now
                    );

            assertEquals("Full error", ex.getMessage());
            assertEquals("ERROR", ex.status);
            assertEquals("ERR_001", ex.errCode);
            assertEquals(now, ex.timestamp);
            assertNull(ex.getCause());
        }
    }

    @Nested
    @DisplayName("Constructor con cause")
    class CauseConstructor {

        @Test
        @DisplayName("Debe asignar mensaje y causa correctamente")
        void should_set_message_and_cause() {
            Throwable cause = new IllegalArgumentException("Invalid arg");

            OrchestratorClientException ex =
                    new OrchestratorClientException("Wrapped error", cause);

            assertEquals("Wrapped error", ex.getMessage());
            assertEquals(cause, ex.getCause());
            assertNull(ex.status);
            assertNull(ex.errCode);
            assertNull(ex.timestamp);
        }
    }

    @Test
    @DisplayName("Debe ser instancia de RuntimeException")
    void should_be_instance_of_runtime_exception() {
        OrchestratorClientException ex =
                new OrchestratorClientException("Test");

        assertInstanceOf(RuntimeException.class, ex);
    }
}