package com.sesame.mscandidature.exception;

public class JobNotFoundException extends RuntimeException {

    public JobNotFoundException(Long id) {
        super("Job introuvable : id = " + id);
    }
}
