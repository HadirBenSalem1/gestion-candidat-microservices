package com.sesame.mscandidat.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * TP Config : lit app.message depuis le Config Server.
 * @RefreshScope : apres POST /actuator/refresh, la nouvelle valeur est prise
 * en compte SANS redemarrer le MS (configuration a chaud).
 */
@RestController
@RefreshScope
public class ConfigController {

    @Value("${app.message:Config Server non joignable}")
    private String message;

    @GetMapping("/config/message")
    public Map<String, String> message() {
        return Map.of("service", "ms-candidat", "message", message);
    }
}
