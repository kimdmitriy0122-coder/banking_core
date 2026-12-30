package org.example.banking_core.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.type.AccountStatus;
import org.example.banking_core.domain.type.AccountType;
import org.example.banking_core.domain.type.CurrencyType;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "accounts",
        uniqueConstraints = {
                @UniqueConstraint(name = "unq_account_number", columnNames = "account_number")
        },
        check = {@CheckConstraint(name = "chk_currency", constraint = "currency ~ '^[A-Z]{3}$'"),
                @CheckConstraint(name = "chk_account_number_length", constraint = "LENGTH(account_number) = 20")
        }
)
@NoArgsConstructor
@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;
/**
 * номер счета оставлен String, т.к. есть тенденции о номере счета
 * где учавствуют не только цифры, но и буквы
 * поэтому оставил так, без проверки на числовое выражение
 * */
    @Column(name = "account_number", nullable = false, length = 20, updatable = false)
    String accountNumber;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    Client client;

    @Column(name = "account_type", nullable = false, length = 15)
    @Enumerated(EnumType.STRING)
    AccountType accountType;

    @Column(name = "currency", nullable = false, length = 3)
    @Enumerated(EnumType.STRING)
    CurrencyType currency;

    @Column(name = "account_status", nullable = false, length = 100)
    @Enumerated(EnumType.STRING)
    AccountStatus status;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;

    @Version
    Long version;
}
