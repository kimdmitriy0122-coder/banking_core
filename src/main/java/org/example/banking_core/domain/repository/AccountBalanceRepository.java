package org.example.banking_core.domain.repository;

import org.example.banking_core.domain.entity.AccountBalance;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface AccountBalanceRepository
        extends JpaRepository<AccountBalance, UUID> {

    Optional<AccountBalance> findByFinancialAccount_Id(UUID accountId);

    boolean existsByFinancialAccount_Id(UUID accountId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT ab
            FROM AccountBalance ab
            WHERE ab.financialAccount.id = :accountId
            """)
    Optional<AccountBalance> findByFinancialAccountIdForUpdate(
            @Param("accountId") UUID accountId
    );
}