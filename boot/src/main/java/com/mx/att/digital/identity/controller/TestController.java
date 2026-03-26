package com.mx.att.digital.identity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 * REST controller that exposes test or support endpoints for validating the availability of the
 * identity service.
 */
@RestController
public class TestController {

    /**
     * Returns a simple health-style greeting payload.
     *
     * @return JSON string with a greeting message
     */
    @GetMapping("/diHola")
    public String diHola() {
        return "{\"messge\":\"Hola\"}";
    }

}
