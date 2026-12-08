package com.sesame.mscandidature.client;

import com.sesame.mscandidature.dto.Candidat;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.Map;

/**
 * Client OpenFeign vers le MS Candidat.
 * name = spring.application.name du MS Candidat.
 * Aucun url : c'est Eureka qui fournit l'adresse (et le load balancing).
 */
@FeignClient(name = "ms-candidat")
public interface CandidatClient {

    @GetMapping("/candidats/{candidat-id}")
    Candidat getCandidatById(@PathVariable("candidat-id") Long candidatId);

    // Pour observer le load balancing entre les instances 8081 et 8083
    @GetMapping("/api/instance")
    Map<String, String> getInstance();
}
