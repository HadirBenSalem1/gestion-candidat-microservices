package com.sesame.mscandidat.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Candidat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idCandidat;

    String nom;
    String prenom;
    String email;
    String cin;
}
