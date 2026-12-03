package org.example.banking_core.domain.repository;

import org.example.banking_core.domain.entity.LedgerEntry;
import org.example.banking_core.domain.entity.EntryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface LedgerEntryRepository
        extends JpaRepository<LedgerEntry, UUID> {

    List<LedgerEntry> findAllByJournalEntry_Id(UUID journalEntryId);

    List<LedgerEntry> findAllByAccount_Id(UUID accountId);

    List<LedgerEntry> findAllByAccount_IdAndCreatedAtBetween(
            UUID accountId,
            Instant start,
            Instant end
    );

    List<LedgerEntry> findAllByJournalEntry_IdAndEntryType(
            UUID journalEntryId,
            EntryType entryType
    );
}