package com.sesame.mscandidat.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * Indique quelle instance a repondu : sert a observer le load balancing
 * (TP Communication : 2 instances sur 8081 et 8083).
 */
@RestController
public class InstanceController {

    @Value("${spring.application.name}")
    private String name;

    @Value("${server.port}")
    private String port;

    @GetMapping("/api/instance")
    public Map<String, String> getInstance() {
        return Map.of("service", name, "port", port);
    }
}
