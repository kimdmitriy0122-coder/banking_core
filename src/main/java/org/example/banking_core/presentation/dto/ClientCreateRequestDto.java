package org.example.banking_core.presentation.dto;

import jakarta.validation.constraints.NotNull;
import org.example.banking_core.domain.type.ClientType;

public record ClientCreateRequestDto (
        @NotNull
        ClientType clientType
){
}
