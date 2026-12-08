package com.sesame.mscandidature.exception;

public class CandidatNotFoundException extends RuntimeException {

    public CandidatNotFoundException(Long id) {
        super("Candidat introuvable : id = " + id);
    }
}
