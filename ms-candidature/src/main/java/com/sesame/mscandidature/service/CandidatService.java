package com.sesame.mscandidature.service;

import com.sesame.mscandidature.client.CandidatClient;
import com.sesame.mscandidature.dto.Candidat;
import com.sesame.mscandidature.exception.CandidatNotFoundException;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Appel du MS Candidat protege par un Circuit Breaker (Resilience4j).
 * Si ms-candidat est arrete ou en panne, on ne propage pas l'erreur
 * (pas de panne en cascade) : la methode de secours renvoie un candidat fictif.
 */
@Service
@RequiredArgsConstructor
public class CandidatService {

    public static final String CIN_FICTIF = "Fictitious number";

    private final CandidatClient candidatClient;

    @CircuitBreaker(name = "candidatService", fallbackMethod = "candidatParDefaut")
    public Candidat getCandidat(Long candidatId) {
        return candidatClient.getCandidatById(candidatId);
    }

    // Fallback 1 : le MS a repondu 404 -> ce n'est pas une panne, le candidat n'existe pas
    public Candidat candidatParDefaut(Long candidatId, FeignException.NotFound e) {
        throw new CandidatNotFoundException(candidatId);
    }

    // Fallback 2 : MS en panne / injoignable / circuit ouvert -> candidat fictif
    // (memes parametres que la methode protegee + Exception, meme type de retour)
    public Candidat candidatParDefaut(Long candidatId, Exception e) {
        System.out.println("Fallback Circuit Breaker : " + e.getClass().getSimpleName() + " - " + e.getMessage());
        Candidat candidat = new Candidat();
        candidat.setIdCandidat(candidatId);
        candidat.setNom("Inconnu");
        candidat.setCin(CIN_FICTIF);
        return candidat;
    }
}
