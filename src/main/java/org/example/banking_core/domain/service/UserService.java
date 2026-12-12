package org.example.banking_core.domain.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.User;
import org.example.banking_core.domain.mapper.UserMapper;
import org.example.banking_core.domain.repository.UserRepository;
import org.example.banking_core.presentation.dto.UserListRequestDto;
import org.example.banking_core.presentation.dto.UserUpdateRequestDto;
import org.example.banking_core.presentation.dto.UserResponseDto;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public class UserService {
    UserRepository repository;
    UserMapper mapper;
    public UUID createNewUser(UserUpdateRequestDto dto) {
        User user = mapper.toUser(dto);

        // 2. Формируем URI вида: http://localhost:8080/api/users/42
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()       // берет текущий путь (/api/users)
                .path("/{id}")              // добавляет шаблон параметра
                .buildAndExpand(user)
                .toUri();
        return null;
    }
    
    public @Nullable UserResponseDto getUserById(UUID id) {
        return null;
    }

    public Page<UserResponseDto> getUserList(UserListRequestDto userListRequestDto) {
        return null;
    }

    public UserResponseDto updateUser(UserUpdateRequestDto dto){
        return null;
    }
}
