package org.example.banking_core.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.type.AccountStatus;
import org.example.banking_core.domain.type.AccountType;
import org.example.banking_core.domain.type.CurrencyType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "financial_accounts",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_financial_accounts_account_number",
                        columnNames = "account_number"
                )
        },
        check = {@CheckConstraint(name = "chk_financial_accounts_currency",
                constraint = "currency ~ '^[A-Z]{3}$'"),
                @CheckConstraint(name = "chk_financial_accounts_status",
                        constraint = "status IN ('ACTIVE', 'BLOCKED', 'CLOSED')"),
                @CheckConstraint(name = "chk_financial_accounts_account_number",
                        constraint = "account_number ~ '^[0-9]{20}$'")
        }
)
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
//@EntityListeners(AuditingEntityListener.class)
public class FinancialAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @Column(name = "account_number",
            nullable = false,
            updatable = false,
            length = 20)
    String accountNumber;

    @ManyToOne(targetEntity = Owner.class, optional = false)
    @JoinColumn(
            name = "owner_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_financial_accounts_owner"))
    Owner owner;

    @Column(name = "account_type", nullable = false)
    @Enumerated(EnumType.STRING)
    AccountType accountType;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    CurrencyType currency;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    AccountStatus status;

    @Version
    Long version;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;
}
