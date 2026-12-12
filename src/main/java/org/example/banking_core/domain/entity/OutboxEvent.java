package org.example.banking_core.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.type.EventStatus;
import org.example.banking_core.domain.type.EventType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "outbox_events")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class OutboxEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(name = "aggregate_type", nullable = false, updatable = false, length = 100)
    String aggregateType;

    @Column(name = "aggregate_id", nullable = false, updatable = false)
    UUID aggregateId;

    @Column(name = "event_type", nullable = false, updatable = false, length = 100)
    @Enumerated(EnumType.STRING)
    EventType eventType;

    @Column(nullable = false, updatable = false)
    @JdbcTypeCode(SqlTypes.JSON)
    String payload;

    @Column(name = "event_status", nullable = false)
    @Enumerated(EnumType.STRING)
    EventStatus eventStatus;

    @Column(nullable = false)
    Integer attempts = 0;

    @Column(name = "next_attempt_at")
    Instant nextAttemptAt;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;

    @Column(name = "published_at")
    Instant publishedAt;

    @Column(name = "last_error")
    String lastError;
}
