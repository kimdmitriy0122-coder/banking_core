package org.example.banking_core.presentation.dto;

import org.example.banking_core.domain.type.CurrencyType;
import org.example.banking_core.domain.type.DirectionType;
import org.example.banking_core.domain.type.TransactionStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransactionResponseDto(
        UUID id,
        UUID operationId,
        Long documentSequence,
        String accountANumber,
        String accountBNumber,
        BigDecimal amount,
        CurrencyType currency,
        DirectionType direction,
        TransactionStatus transactionStatus,
        Instant createdAt,
        Byte documentNumber,
        UUID originalId
) {
}
