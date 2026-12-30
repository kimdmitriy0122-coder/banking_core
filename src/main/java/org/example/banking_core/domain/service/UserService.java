package org.example.banking_core.domain.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.User;
import org.example.banking_core.domain.exception.InvalidUserStatusTransitionException;
import org.example.banking_core.domain.exception.UserNotFoundException;
import org.example.banking_core.domain.mapper.UserMapper;
import org.example.banking_core.domain.repository.UserRepository;
import org.example.banking_core.domain.service.transaction.UserServiceTransaction;
import org.example.banking_core.domain.type.UserStatus;
import org.example.banking_core.presentation.dto.UserCreateDto;
import org.example.banking_core.presentation.dto.UserUpdateRequestDto;
import org.example.banking_core.presentation.dto.UserResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
public class UserService {
    UserMapper userMapper;
    UserServiceTransaction transaction;
    UserRepository userRepository;

    public URI createNewUser(UserCreateDto dto) {
        User user = userMapper.toUser(dto);
        transaction.createUser(user);
        // 2. Формируем URI вида: http://localhost:8080/api/users/42
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()       // берет текущий путь (/api/users)
                .path("/{id}")              // добавляет шаблон параметра
                .buildAndExpand(user.getId())
                .toUri();
        return location;
    }
    
    public UserResponseDto getUserById(UUID id) {
        User user = userRepository
                .findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return userMapper.toUserResponseDto(user);
    }

    public Page<UserResponseDto> getUserList(int page, int size) {
        return userMapper.toPageUserResponseDto(userRepository.findAll(PageRequest.of(page, size)));
    }

    public UserResponseDto updateUser(UserUpdateRequestDto dto, UUID id){
        User user = transaction.updateUser(id, dto);
        return userMapper.toUserResponseDto(user);
    }

    public void changeStatusUser(UUID id, UserStatus status){
        if(status == null)
            throw new InvalidUserStatusTransitionException("Status cannot be null");
        transaction.changeStatusUser(id, status);
    }
}
