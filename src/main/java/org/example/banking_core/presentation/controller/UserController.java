package org.example.banking_core.presentation.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.type.UserStatus;
import org.example.banking_core.presentation.dto.UserCreateDto;
import org.example.banking_core.presentation.dto.UserUpdateRequestDto;
import org.example.banking_core.presentation.dto.UserResponseDto;
import org.example.banking_core.domain.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RequestMapping("/api/v1/users")
@RestController
@RequiredArgsConstructor
@Validated
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserController {
    UserService service;

    @PostMapping
    public ResponseEntity<Void> createNewUser(@RequestBody @Valid UserCreateDto dto){
        URI location = service.createNewUser(dto);
        return ResponseEntity
                .created(location)
                .build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> getUser(@PathVariable UUID id) {
        return ResponseEntity.ok(
                service.getUserById(id)
        );
    }

    @GetMapping
    public Page<UserResponseDto> getUserList(@RequestParam @PositiveOrZero int page,
                                             @RequestParam @Positive @Max(100) int size) {
        return service.getUserList(page, size);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<UserResponseDto> updateUser(@RequestBody @Valid UserUpdateRequestDto dto,
                                                      @PathVariable UUID id) {
        return ResponseEntity.ok(service.updateUser(dto, id));
    }

    @PatchMapping("{id}/change_status")
    public ResponseEntity<Void> changeStatusUser(@PathVariable UUID id,
                                                            @RequestParam UserStatus status) {
        service.changeStatusUser(id, status);
        return ResponseEntity
                .ok()
                .build();
    }
}
