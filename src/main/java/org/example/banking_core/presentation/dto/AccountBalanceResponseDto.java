package org.example.banking_core.presentation.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountBalanceResponseDto(
        UUID accountId,
        BigDecimal factBalance,
        BigDecimal availableBalance
) {
}
