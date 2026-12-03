package org.example.banking_core.domain.repository;

import org.example.banking_core.domain.entity.FinancialAccount;
import org.example.banking_core.domain.type.AccountStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FinancialAccountRepository
        extends JpaRepository<FinancialAccount, UUID> {

    Optional<FinancialAccount> findByAccountNumber(String accountNumber);

    List<FinancialAccount> findAllByOwner_Id(UUID ownerId);

    List<FinancialAccount> findAllByStatus(AccountStatus status);

    List<FinancialAccount> findAllByOwner_IdAndStatus(
            UUID ownerId,
            AccountStatus status
    );

    boolean existsByAccountNumber(String accountNumber);
}