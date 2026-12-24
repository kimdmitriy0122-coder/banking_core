package org.example.banking_core.domain.exception;

public class InvalidUserStatusTransitionException extends RuntimeException {
    public InvalidUserStatusTransitionException(String message) {
        super(message);
    }
}
