package org.example.banking_core.presentation.dto;

import org.example.banking_core.domain.type.ClientStatus;
import org.example.banking_core.domain.type.ClientType;

import java.time.Instant;
import java.util.UUID;

public record ClientResponseDto(
        UUID id,
        ClientType clientType,
        ClientStatus clientStatus,
        Instant createdAt,
        Instant updatedAt
) {}
