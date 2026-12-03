package org.example.banking_core.domain.repository;

import org.example.banking_core.domain.entity.Hold;
import org.example.banking_core.domain.entity.HoldStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface HoldRepository
        extends JpaRepository<Hold, UUID> {

    Optional<Hold> findByExternalHoldId(String externalHoldId);

    boolean existsByExternalHoldId(String externalHoldId);

    List<Hold> findAllByAccount_Id(UUID accountId);

    List<Hold> findAllByAccount_IdAndStatus(
            UUID accountId,
            HoldStatus status
    );

    List<Hold> findAllByStatus(HoldStatus status);

    List<Hold> findAllByExpiresAtBeforeAndStatus(
            Instant now,
            HoldStatus status
    );
}