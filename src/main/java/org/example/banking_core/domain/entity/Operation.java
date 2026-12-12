package org.example.banking_core.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.type.OperationStatus;
import org.example.banking_core.domain.type.OperationType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Table(name = "operations",
        uniqueConstraints = @UniqueConstraint(
                name = "unq_initializer_id_idempotency_key",
                columnNames = {"initializer_id","idempotency_key"}),
        check = {
                @CheckConstraint(
                        name = "chk_idempotency_key_spaces",
                        constraint = "idempotency_key != [[:space:]]"),
                @CheckConstraint(
                        name = "chk_idempotency_key_length",
                        constraint = "LENGTH(idempotency_key) = 20"),
                @CheckConstraint(
                        name = "chk_completed_at_last_date",
                        constraint = "completed_at >= created_at AND completed_at >= updated_at")
        }
)
@Getter
@Setter
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Operation {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(name = "operation_type", nullable = false)
    @Enumerated(EnumType.STRING)
    OperationType operationType;

    @Column(name = "operation_status", nullable = false)
    @Enumerated(EnumType.STRING)
    OperationStatus operationStatus;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "initializer_id", nullable = false)
    User initiator;

    String description;

    @Column(name = "idempotency_key", nullable = false, updatable = false, length = 20)
    String idempotencyKey;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;

    @Column(name = "completed_at")
    Instant completedAt;
}
