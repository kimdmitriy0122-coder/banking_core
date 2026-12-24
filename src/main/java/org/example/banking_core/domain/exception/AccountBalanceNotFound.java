package org.example.banking_core.domain.exception;

public class AccountBalanceNotFound extends RuntimeException {
    public AccountBalanceNotFound(String message) {
        super(message);
    }
}
