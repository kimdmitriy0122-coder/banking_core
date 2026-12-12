package org.example.banking_core.presentation.dto;

import jakarta.validation.constraints.NotNull;
import org.example.banking_core.domain.type.UserType;
import org.hibernate.validator.constraints.Length;

public record UserUpdateRequestDto(
        @NotNull
        String username,
        @NotNull
        @Length(min = 10, max = 32)
        String password,
        @NotNull
        UserType userType,
        @NotNull
        @Length(min = 1, max = 32)
        String firstName,
        @NotNull
        @Length(min = 1, max = 50)
        String lastName) {
}
