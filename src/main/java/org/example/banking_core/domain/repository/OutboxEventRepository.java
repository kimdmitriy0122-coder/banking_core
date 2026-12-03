package org.example.banking_core.domain.repository;

import org.example.banking_core.domain.entity.OutboxEvent;
import org.example.banking_core.domain.entity.OutboxStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OutboxEventRepository
        extends JpaRepository<OutboxEvent, UUID> {

    Optional<OutboxEvent> findByEventId(UUID eventId);

    boolean existsByEventId(UUID eventId);

    List<OutboxEvent> findAllByStatus(OutboxStatus status);

    List<OutboxEvent> findAllByStatusOrderByCreatedAtAsc(
            OutboxStatus status
    );

    List<OutboxEvent> findAllByStatusAndNextAttemptAtBefore(
            OutboxStatus status,
            Instant now
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT e
            FROM OutboxEvent e
            WHERE e.status = :status
            ORDER BY e.createdAt ASC
            """)
    List<OutboxEvent> findPendingEventsForUpdate(
            @Param("status") OutboxStatus status
    );
}