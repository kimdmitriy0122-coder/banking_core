package org.example.banking_core.presentation.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserUpdateRequestDto(
        @Pattern(
                regexp = "^[A-Z]+[a-z]*$",
                message = "Имя должно начинаться с заглавной буквы"
        )
        @Size(max = 32)
        String firstName,

        @Pattern(regexp = "^[A-Z]+[a-z]*$")
        @Size(max = 50)
        String lastName,

        @Email
        String email
)
{}
