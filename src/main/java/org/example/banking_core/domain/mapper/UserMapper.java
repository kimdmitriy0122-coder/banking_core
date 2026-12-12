package org.example.banking_core.domain.mapper;

import org.example.banking_core.domain.entity.User;
import org.example.banking_core.presentation.dto.UserUpdateRequestDto;
import org.mapstruct.Mapper;

@Mapper
public interface UserMapper {
    User toUser(UserUpdateRequestDto userUpdateRequestDto);
}
