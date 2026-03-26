package com.mx.att.digital.identity.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

/**
 * Spring configuration class that customizes and exposes the Jackson {@code ObjectMapper} used
 * for JSON serialization and deserialization.
 */
@Configuration
public class JacksonConfig {

    /**
     * Creates the shared {@link ObjectMapper} for the application.
     *
     * @param builder Spring Boot Jackson builder with the framework defaults
     * @return an {@link ObjectMapper} configured for Java time serialization
     */
    @Bean
    public ObjectMapper objectMapper(Jackson2ObjectMapperBuilder builder) {
        // Usa el builder auto-configurado por Spring Boot y añade JavaTimeModule explícitamente
        ObjectMapper mapper = builder
                .createXmlMapper(false)
                .build();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }
}
