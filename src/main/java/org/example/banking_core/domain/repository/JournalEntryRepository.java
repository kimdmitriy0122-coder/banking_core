package org.example.banking_core.domain.repository;

import org.example.banking_core.domain.entity.JournalEntry;
import org.example.banking_core.domain.entity.JournalEntryStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface JournalEntryRepository
        extends JpaRepository<JournalEntry, UUID> {

    Optional<JournalEntry> findByExternalTransactionId(String externalTransactionId);

    boolean existsByExternalTransactionId(String externalTransactionId);

    List<JournalEntry> findAllByStatus(JournalEntryStatus status);

    List<JournalEntry> findAllByCreatedAtBetween(
            Instant start,
            Instant end
    );

    List<JournalEntry> findAllByEntries_Account_Id(UUID accountId);

    List<JournalEntry> findAllByOwner_Id(UUID ownerId);
}