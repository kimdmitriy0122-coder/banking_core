package org.example.banking_core.presentation.dto;

import org.example.banking_core.domain.type.OperationStatus;
import org.example.banking_core.domain.type.OperationType;

import java.time.Instant;
import java.util.UUID;

public record OperationResponseDto(
        UUID id,
        OperationType operationType,
        OperationStatus operationStatus,
        UUID initializerId,
        String description,
        Instant createdAt,
        Instant updatedAt
) {
}
