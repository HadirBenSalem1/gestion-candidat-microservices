package com.sesame.mscandidature.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

/** Gere proprement le cas "candidat / job introuvable" : reponse 404 avec un message clair. */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({CandidatNotFoundException.class, JobNotFoundException.class})
    public ResponseEntity<Map<String, String>> handleNotFound(RuntimeException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erreur", e.getMessage()));
    }
}
