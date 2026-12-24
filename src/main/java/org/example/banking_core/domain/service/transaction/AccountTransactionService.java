package org.example.banking_core.domain.service.transaction;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.Account;
import org.example.banking_core.domain.entity.AccountBalance;
import org.example.banking_core.domain.exception.BankingAccountNotFoundException;
import org.example.banking_core.domain.repository.AccountBalanceRepository;
import org.example.banking_core.domain.repository.AccountRepository;
import org.example.banking_core.domain.type.AccountStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.UUID;


@Service
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AccountTransactionService {
    AccountRepository accountRepository;
    AccountBalanceRepository accountBalanceRepository;

    @Transactional
    public void createAccount(Account account){
        accountRepository.saveAndFlush(account);
        accountBalanceRepository.saveAndFlush(
                AccountBalance
                        .builder()
                        .account(account)
                        .factBalance(BigDecimal.valueOf(0))
                        .availableBalance(BigDecimal.valueOf(0))
                        .build()
        );
    }

    @Transactional
    public Account changeStatus(UUID id, AccountStatus status){
        Account account = accountRepository.findById(id).orElseThrow(() ->
                new BankingAccountNotFoundException("not found account with such id " + id));
        account.setStatus(status);
        return accountRepository.saveAndFlush(account);
    }
}
