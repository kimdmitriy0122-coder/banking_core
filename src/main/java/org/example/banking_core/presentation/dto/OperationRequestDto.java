package org.example.banking_core.presentation.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.banking_core.domain.type.OperationType;

import java.util.UUID;

public record OperationRequestDto(
        @NotNull
        OperationType operationType,
        @NotNull
        UUID initializerId,
        String description,
        @NotBlank
        String idempotencyKey
) {
}