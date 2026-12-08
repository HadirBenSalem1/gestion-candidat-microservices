package com.sesame.mscandidature.controller;

import com.sesame.mscandidature.client.CandidatClient;
import com.sesame.mscandidature.entity.Candidature;
import com.sesame.mscandidature.service.CandidatureService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/candidatures")
@RequiredArgsConstructor
public class CandidatureController {

    private final CandidatureService candidatureService;
    private final CandidatClient candidatClient;

    // POST /candidatures?candidatId=1&jobId=1&dateCandidature=2026-12-07
    @PostMapping
    public Candidature createCandidature(@RequestParam Long candidatId,
                                         @RequestParam Long jobId,
                                         @RequestParam String dateCandidature) {
        return candidatureService.createCandidature(candidatId, jobId, LocalDate.parse(dateCandidature));
    }

    @GetMapping
    public List<Candidature> getAll() {
        return candidatureService.getAll();
    }

    @GetMapping("/candidat/{candidat-id}")
    public List<Candidature> getByCandidat(@PathVariable("candidat-id") Long candidatId) {
        return candidatureService.getByCandidat(candidatId);
    }

    // Observer le load balancing : le port alterne entre 8081 et 8083
    @GetMapping("/instance-test")
    public Map<String, String> instanceTest() {
        return candidatClient.getInstance();
    }
}
