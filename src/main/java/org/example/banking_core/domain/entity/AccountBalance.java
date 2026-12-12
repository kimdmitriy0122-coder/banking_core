package org.example.banking_core.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Table(name = "account_balances", uniqueConstraints = {
        @UniqueConstraint(name = "unq_account_id", columnNames = "account_id")
}, check = {
        @CheckConstraint(name = "chk_balance_not_negative", constraint = "fact_balance >= 0 AND available_balance >= 0"),
        @CheckConstraint(name = "chk_available_less_fact", constraint = "available_balance <= fact_balance")
})
@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AccountBalance {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id", nullable = false)
    Account account;

    @Column(name = "fact_balance", nullable = false, scale = 2)
    BigDecimal factBalance;

    @Column(name = "available_balance", nullable = false, scale = 2)
    BigDecimal availableBalance;

    @Version
    Long version;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;
}
