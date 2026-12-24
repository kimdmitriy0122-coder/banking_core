package org.example.banking_core.domain.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.AccountBalance;
import org.example.banking_core.domain.exception.AccountBalanceNotFound;
import org.example.banking_core.domain.mapper.AccountBalanceMapper;
import org.example.banking_core.domain.repository.AccountBalanceRepository;
import org.example.banking_core.presentation.dto.AccountBalanceResponseDto;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountBalanceService {
    AccountBalanceRepository accountBalanceRepository;
    AccountBalanceMapper accountBalanceMapper;

    public AccountBalanceResponseDto getBalanceByAccountId(UUID accountId){
        AccountBalance accountBalance = accountBalanceRepository
                .findByAccountId(accountId)
                .orElseThrow(() -> new AccountBalanceNotFound("no such balance with account_id " + accountId));
        return accountBalanceMapper.toAccountBalanceResponseDto(accountBalance);
    }

    public AccountBalanceResponseDto getBalanceById(UUID id){
        AccountBalance accountBalance = accountBalanceRepository
                .findById(id)
                .orElseThrow(() -> new AccountBalanceNotFound("no such balance with id " + id));
        return accountBalanceMapper.toAccountBalanceResponseDto(accountBalance);
    }
}
