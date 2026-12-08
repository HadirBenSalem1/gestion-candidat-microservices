package com.sesame.mscandidat.controller;

import com.sesame.mscandidat.entity.Candidat;
import com.sesame.mscandidat.repository.CandidatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidats")
@RequiredArgsConstructor
public class CandidatController {

    private final CandidatRepository candidatRepository;

    // Afficher tous les candidats
    @GetMapping
    public List<Candidat> getAll() {
        return candidatRepository.findAll();
    }

    // Afficher un candidat par id (endpoint appele par ms-candidature via OpenFeign)
    @GetMapping("/{candidat-id}")
    public ResponseEntity<Candidat> getById(@PathVariable("candidat-id") Long id) {
        return candidatRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());   // 404 si introuvable
    }

    // Afficher les candidats par nom
    @GetMapping("/nom/{nom}")
    public List<Candidat> getByNom(@PathVariable String nom) {
        return candidatRepository.findByNom(nom);
    }

    // Ajouter un candidat
    @PostMapping
    public Candidat add(@RequestBody Candidat candidat) {
        return candidatRepository.save(candidat);
    }

    // Modifier un candidat
    @PutMapping("/{candidat-id}")
    public ResponseEntity<Candidat> update(@PathVariable("candidat-id") Long id, @RequestBody Candidat nouveau) {
        return candidatRepository.findById(id).map(c -> {
            c.setNom(nouveau.getNom());
            c.setPrenom(nouveau.getPrenom());
            c.setEmail(nouveau.getEmail());
            c.setCin(nouveau.getCin());
            return ResponseEntity.ok(candidatRepository.save(c));
        }).orElse(ResponseEntity.notFound().build());
    }

    // Supprimer un candidat
    @DeleteMapping("/{candidat-id}")
    public ResponseEntity<Void> delete(@PathVariable("candidat-id") Long id) {
        if (!candidatRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        candidatRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
