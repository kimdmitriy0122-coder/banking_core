package org.example.banking_core.presentation.dto;

import jakarta.validation.constraints.*;
import org.example.banking_core.domain.type.UserType;
import org.example.banking_core.domain.validation.annotation.UserTypeUsernameCheck;

@UserTypeUsernameCheck
public record UserCreateDto(
        @Size(min = 1, max = 100)
        @NotBlank
        String username,

        @Size(min = 8, max = 32)
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,32}$",
                message = "Пароль должен содержать от 8 до 32 символов, заглавную и строчную буквы, цифру и спецсимвол"
        )
        String password,

        @Pattern(regexp = "^[A-Z]+[a-z]*$", message = "имя должно начинаться с заглавной буквы и содержать минимум" +
                "1 букву")
        String firstName,

        @Pattern(regexp = "^[A-Z]+[a-z]*$")
        String lastName,

        @Email
        String email,

        @NotNull
        UserType userType
) {}
