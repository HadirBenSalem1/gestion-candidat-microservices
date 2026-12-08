package com.sesame.mscandidature.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

/**
 * Candidature d'un candidat a un job.
 * candidatId et jobId sont de SIMPLES REFERENCES vers les MS Candidat et Job,
 * pas des relations JPA (@ManyToOne) : sinon couplage fort entre MS.
 */
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Candidature {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idCandidature;

    LocalDate dateCandidature;
    boolean estValide;

    Long candidatId;
    Long jobId;
}
