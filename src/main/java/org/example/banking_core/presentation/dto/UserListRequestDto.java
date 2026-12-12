package org.example.banking_core.presentation.dto;

import org.example.banking_core.domain.type.UserStatus;
import org.example.banking_core.domain.type.UserType;
import org.springframework.web.bind.annotation.RequestParam;

public record UserListRequestDto(
        int page,
        int size,
        UserType userType,
        UserStatus userStatus

){}