package org.example.banking_core.presentation.dto;

import jakarta.validation.constraints.NotNull;
import org.example.banking_core.domain.type.AccountStatus;
import org.example.banking_core.domain.type.AccountType;
import org.example.banking_core.domain.type.CurrencyType;
import org.hibernate.validator.constraints.Length;

public record AccountCreateRequestDto(
        @NotNull
                @Length(min = 20, max = 20)
        String accountNumber,
        @NotNull
        AccountType accountType,
        @NotNull
        CurrencyType currency,
        @NotNull
        AccountStatus status
) {
}
