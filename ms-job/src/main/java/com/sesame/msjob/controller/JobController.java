package com.sesame.msjob.controller;

import com.sesame.msjob.entity.Job;
import com.sesame.msjob.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobRepository jobRepository;

    // Afficher tous les jobs
    @GetMapping
    public List<Job> getAll() {
        return jobRepository.findAll();
    }

    // Afficher un job par id (appele par ms-candidature via OpenFeign)
    @GetMapping("/{job-id}")
    public ResponseEntity<Job> getById(@PathVariable("job-id") Long id) {
        return jobRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Afficher les jobs par nom
    @GetMapping("/nom/{nom}")
    public List<Job> getByNom(@PathVariable String nom) {
        return jobRepository.findByNom(nom);
    }

    // Modifier l'etat du poste : PUT /jobs/2/etat?disponible=true (oui) ou false (non)
    @PutMapping("/{job-id}/etat")
    public ResponseEntity<Job> changerEtat(@PathVariable("job-id") Long id, @RequestParam boolean disponible) {
        return jobRepository.findById(id).map(job -> {
            job.setDisponible(disponible);
            return ResponseEntity.ok(jobRepository.save(job));
        }).orElse(ResponseEntity.notFound().build());
    }
}
