package org.example.banking_core.presentation.controller;


import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.service.AccountBalanceService;
import org.example.banking_core.presentation.dto.AccountBalanceResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/api/v1/account-balances")
public class AccountBalanceController {
    AccountBalanceService accountBalanceService;

    @GetMapping("/account/{accountId}")
    public ResponseEntity<AccountBalanceResponseDto> getBalanceByBalanceId(@PathVariable UUID accountId){
        return ResponseEntity.ok(
                accountBalanceService.getBalanceByAccountId(accountId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountBalanceResponseDto> getBalanceById(@PathVariable UUID id){
        return ResponseEntity.ok(
                accountBalanceService.getBalanceById(id)
        );
    }
}
