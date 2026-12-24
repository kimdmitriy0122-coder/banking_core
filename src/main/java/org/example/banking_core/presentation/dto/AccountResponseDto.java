package org.example.banking_core.presentation.dto;

import org.example.banking_core.domain.type.AccountStatus;
import org.example.banking_core.domain.type.AccountType;
import org.example.banking_core.domain.type.CurrencyType;

import java.util.UUID;

public record AccountResponseDto(
        UUID id,
        String accountNumber,
        AccountType accountType,
        CurrencyType currency,
        AccountStatus status
) {
}
