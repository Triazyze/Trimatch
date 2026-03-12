package fr.trimatch.backend.exception;

import java.time.Instant;

public record GlobalError(
        Instant timestamp,
        int status,
        String error,
        String message) {
}
