package com.sesame.mscandidature.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

/**
 * DTO : donnees d'un candidat recues du MS Candidat via OpenFeign.
 * Ce n'est PAS une entite JPA (pas de table, pas de relation entre MS).
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)   // ignore les champs JSON non declares (ex. email)
public class Candidat {

    Long idCandidat;
    String nom;
    String prenom;
    String cin;
}
