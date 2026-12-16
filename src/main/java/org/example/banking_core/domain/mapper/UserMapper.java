package org.example.banking_core.domain.mapper;

import org.example.banking_core.domain.entity.User;
import org.example.banking_core.presentation.dto.UserCreateDto;
import org.example.banking_core.presentation.dto.UserResponseDto;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserCreateDto userCreateDto);

    UserResponseDto toUserResponseDto(User user);

    Page<UserResponseDto> toPageUserResponseDto(Page<User> userPage);
}
