package org.example.banking_core.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.type.HoldStatus;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "holds", check = {
        @CheckConstraint(name = "chk_amount_positive", constraint = "amount > 0"),
        @CheckConstraint(name = "chk_expires_after_all",
                constraint = "expires_at > created_at AND " +
                        "(expires_at > completed_at OR completed_at IS NULL) AND " +
                        "(expires_at > cancelled_at OR cancelled_at IS NULL)"),
        @CheckConstraint(name = "chk_hold_status_fill_dates",
                constraint = "(hold_status = 'EXPIRED' AND cancelled_at IS NULL AND completed_at IS NULL) OR " +
                        "(hold_status = 'ACTIVE' AND cancelled_at IS NULL AND completed_at IS NULL) OR " +
                        "(hold_status = 'CANCELLED' AND cancelled_at IS NOT NULL AND completed_at IS NULL) OR " +
                        "(hold_status = 'COMPLETED' AND completed_at IS NOT NULL AND cancelled_at IS NULL)")
})
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Hold {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "operation_id", nullable = false, updatable = false)
    Operation operation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false, updatable = false)
    Account account;

    @Column(nullable = false, updatable = false, scale = 2)
    BigDecimal amount;

    @Column(name = "hold_status", nullable = false)
    @Enumerated(EnumType.STRING)
    HoldStatus status;

    @Column(name = "expires_at", updatable = false, nullable = false)
    Instant expiresAt;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;

    @Column(name = "cancelled_at")
    Instant cancelledAt;

    @Column(name = "completed_at")
    Instant completedAt;
}
