package org.example.banking_core.domain.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.Account;
import org.example.banking_core.domain.exception.BankingAccountNotFoundException;
import org.example.banking_core.domain.mapper.AccountMapper;
import org.example.banking_core.domain.repository.AccountRepository;
import org.example.banking_core.domain.service.transaction.AccountTransactionService;
import org.example.banking_core.domain.type.AccountStatus;
import org.example.banking_core.presentation.dto.AccountCreateRequestDto;
import org.example.banking_core.presentation.dto.AccountResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@Service
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountService {
    AccountRepository accountRepository;
    AccountMapper accountMapper;
    AccountTransactionService accountTransactionService;

    public URI createAccount(AccountCreateRequestDto dto){
        Account account = accountMapper.toAccount(dto);
        accountTransactionService.createAccount(account);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(account.getId())
                .toUri();
        return location;
    }

    public AccountResponseDto getAccount(UUID id){
        Account account = accountRepository.findById(id).orElseThrow(
                () -> new BankingAccountNotFoundException("not found account with such id " + id));
        return accountMapper.toAccountResponseDto(account);
    }

    public Page<AccountResponseDto> findAllAccounts(int page, int size){
        Page<Account> accountPage = accountRepository.findAll(PageRequest.of(page, size));
        return accountMapper.toAccountResponseDtoPage(accountPage);
    }

    public AccountResponseDto changeStatus(UUID id, AccountStatus status){
        Account account = accountTransactionService.changeStatus(id, status);
        return accountMapper.toAccountResponseDto(account);
    }

}
