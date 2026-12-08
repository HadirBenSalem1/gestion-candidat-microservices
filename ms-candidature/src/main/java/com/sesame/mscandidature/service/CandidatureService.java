package com.sesame.mscandidature.service;

import com.sesame.mscandidature.client.JobClient;
import com.sesame.mscandidature.dto.Candidat;
import com.sesame.mscandidature.dto.Job;
import com.sesame.mscandidature.entity.Candidature;
import com.sesame.mscandidature.exception.JobNotFoundException;
import com.sesame.mscandidature.repository.CandidatureRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidatureService {

    private final CandidatService candidatService;   // appel Feign + Circuit Breaker
    private final JobClient jobClient;               // appel Feign direct
    private final CandidatureRepository candidatureRepository;

    public Candidature createCandidature(Long candidatId, Long jobId, LocalDate dateCandidature) {
        // 1. Verifier que le candidat existe via Feign (ms-candidat)
        Candidat candidat = candidatService.getCandidat(candidatId);
        System.out.println("Candidat recu du MS Candidat : " + candidat);

        // 2. Verifier que le job existe via Feign (ms-job)
        Job job;
        try {
            job = jobClient.getJobById(jobId);
        } catch (FeignException.NotFound e) {
            throw new JobNotFoundException(jobId);
        }
        System.out.println("Job recu du MS Job : " + job);

        // 3. Creer la candidature
        //    valide seulement si le poste est disponible ET si le candidat n'est pas le candidat fictif du fallback
        Candidature candidature = new Candidature();
        candidature.setCandidatId(candidatId);
        candidature.setJobId(jobId);
        candidature.setDateCandidature(dateCandidature);
        candidature.setEstValide(job.isDisponible() && !CandidatService.CIN_FICTIF.equals(candidat.getCin()));

        // 4. Sauvegarder
        return candidatureRepository.save(candidature);
    }

    public List<Candidature> getAll() {
        return candidatureRepository.findAll();
    }

    public List<Candidature> getByCandidat(Long candidatId) {
        return candidatureRepository.findByCandidatId(candidatId);
    }
}
