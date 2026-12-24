package org.example.banking_core.presentation.handler;

import jakarta.validation.ConstraintViolationException;
import org.example.banking_core.domain.exception.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<Void> handleNoSuchUser(UserNotFoundException e) {
        return ResponseEntity
                .notFound()
                .build();
    }

    @ExceptionHandler(InvalidUserStatusTransitionException.class)
    public ResponseEntity<Void> handleInvalidUserStatus(InvalidUserStatusTransitionException e) {
        return ResponseEntity
                .badRequest()
                .build();
    }

    @ExceptionHandler(ClientNotFoundException.class)
    public ResponseEntity<Void> handleNoSuchClient(ClientNotFoundException e) {
        return ResponseEntity
                .notFound()
                .build();
    }

    @ExceptionHandler(InvalidClientStatusTransitionException.class)
    public ResponseEntity<Void> handleInvalidClientStatus(InvalidClientStatusTransitionException e) {
        return ResponseEntity
                .badRequest()
                .build();
    }

    @ExceptionHandler(AccountBalanceNotFound.class)
    public ResponseEntity<Void> handleAccountBalanceNotFound(AccountBalanceNotFound e) {
        return ResponseEntity
                .notFound()
                .build();
    }

    @ExceptionHandler(BankingAccountNotFoundException.class)
    public ResponseEntity<Void> handleBankingAccountNotFound(BankingAccountNotFoundException e) {
        return ResponseEntity
                .notFound()
                .build();
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Void> handleConstraintViolationException(ConstraintViolationException e) {
        return ResponseEntity
                .badRequest()
                .build();
    }
}
