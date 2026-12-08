package com.sesame.mscandidature.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

/** DTO : donnees d'un job recues du MS Job via OpenFeign. */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class Job {

    Long idJob;
    String nom;
    String service;
    boolean disponible;
}
