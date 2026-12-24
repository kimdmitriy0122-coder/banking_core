package org.example.banking_core.domain.exception;

public class BankingAccountNotFoundException extends RuntimeException {
    public BankingAccountNotFoundException(String message) {
        super(message);
    }
}
