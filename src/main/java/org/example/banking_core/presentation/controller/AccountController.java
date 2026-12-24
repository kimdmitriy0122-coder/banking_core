package org.example.banking_core.presentation.controller;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.type.AccountStatus;
import org.example.banking_core.presentation.dto.AccountCreateRequestDto;
import org.example.banking_core.presentation.dto.AccountResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.example.banking_core.domain.service.AccountService;

import java.net.URI;
import java.util.UUID;

@RestController
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/api/v1/accounts")
public class AccountController {
    AccountService accountService;

    @PostMapping
    public ResponseEntity<Void> createAccount(@RequestBody @Valid AccountCreateRequestDto dto){
        URI location = accountService.createAccount(dto);
        return ResponseEntity
                .created(location)
                .build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponseDto> getAccount(@PathVariable UUID id){
        AccountResponseDto dto = accountService.getAccount(id);
        return ResponseEntity
                .ok(dto);
    }

    @GetMapping
    public Page<AccountResponseDto> getAccountList(@RequestParam @PositiveOrZero int page,
                                                   @RequestParam @Positive @Max(100) int size){
        return accountService.findAllAccounts(page, size);
    }

    @PatchMapping("/{id}/change_status")
    public ResponseEntity<AccountResponseDto> changeStatus(@PathVariable UUID id,
                                                           @RequestParam AccountStatus status){
        AccountResponseDto dto = accountService.changeStatus(id, status);
        return ResponseEntity
                .ok(dto);
    }
}
