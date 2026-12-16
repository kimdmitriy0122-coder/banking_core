package org.example.banking_core.presentation.dto;

import org.example.banking_core.domain.type.UserStatus;
import org.example.banking_core.domain.type.UserType;

import java.time.Instant;

public record UserResponseDto(

        String username,
                              String firstName,
                              String lastName,
                              String email,
                              UserType userType,
                              UserStatus userStatus,
                              Instant createdAt) {
}
