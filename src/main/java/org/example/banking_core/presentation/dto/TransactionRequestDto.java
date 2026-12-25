package org.example.banking_core.presentation.dto;

import jakarta.validation.constraints.*;
import org.example.banking_core.domain.type.CurrencyType;
import org.example.banking_core.domain.type.DirectionType;

import java.math.BigDecimal;
import java.util.UUID;

public record TransactionRequestDto(
        @NotNull
        UUID operationId,
        @NotBlank
        @Size(min = 20, max = 20)
        @Pattern(regexp = "[^A-Za-z0-9]{20}$")
        String accountANumber,
        @NotBlank
        @Size(min = 20, max = 20)
        @Pattern(regexp = "^[A-Za-z0-9]{20}$")
        String accountBNumber,
        @Positive
        BigDecimal amount,
        @NotNull
        CurrencyType currency,
        @NotNull
        DirectionType direction,
        @NotNull
                @Pattern(regexp = "^0")
        Byte documentNumber
) {
}
