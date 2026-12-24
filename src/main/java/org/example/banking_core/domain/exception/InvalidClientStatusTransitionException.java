package org.example.banking_core.domain.exception;

public class InvalidClientStatusTransitionException extends RuntimeException {
    public InvalidClientStatusTransitionException(String message) {
        super(message);
    }
}
