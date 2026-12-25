package org.example.banking_core.domain.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.type.CurrencyType;
import org.example.banking_core.domain.type.DirectionType;
import org.example.banking_core.domain.type.TransactionStatus;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "transactions",
        uniqueConstraints = @UniqueConstraint(
                name = "unq_operation_sequence_number",
                columnNames = {"operation_id", "document_sequence", "document_number"}),
        check = {
                /**
                 * chk_original_id_in_reversed - document_number становится отрицательным, если проводку надо реверсировать
                 * тогда нужно хранить в реверсивной проводке id на оригинальную, которую мы реверсим
                 * */
                @CheckConstraint(name = "chk_currency", constraint = "currency ~ '^[A-Z]{3}$'"),
                @CheckConstraint(name = "chk_document_sequence_positive", constraint = "document_sequence > 0"),
                @CheckConstraint(name = "chk_account_a_b_not_the_same", constraint = "account_a_number != account_b_number"),
                @CheckConstraint(name = "chk_account_a_b_number_length",
                        constraint = "LENGTH(account_a_number) = 20 AND LENGTH(account_b_number) = 20"),
                @CheckConstraint(name = "chk_amount_positive", constraint = "amount > 0"),
                @CheckConstraint(name = "chk_original_not_equal_to_reversed", constraint = "original_id != id"),
                @CheckConstraint(name = "chk_document_number_is_not_null", constraint = "document_number != 0"),
                @CheckConstraint(name = "chk_original_id", constraint = "(document_number < 0 AND original_id IS NOT NULL AND transaction_status = 'CONFIRMED') OR (document_number > 0 AND original_id IS NULL)")
        })
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "operation_id", nullable = false, updatable = false)
    Operation operation;

    @Column(name = "document_sequence", nullable = false, updatable = false)
    Long documentSequence;

    @Column(name = "account_a_number", nullable = false, updatable = false, length = 20)
    String accountANumber;

    @Column(name = "account_b_number", nullable = false, updatable = false, length = 20)
    String accountBNumber;

    @Column(scale = 2, nullable = false, updatable = false)
    BigDecimal amount;

    @Column(name = "currency", nullable = false, updatable = false)
    @Enumerated(EnumType.STRING)
    CurrencyType currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, updatable = false)
    DirectionType direction;

    @Column(name = "transaction_status", nullable = false)
    @Enumerated(EnumType.STRING)
    TransactionStatus transactionStatus;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    Instant updatedAt;

    @Version
    Long version;

    @Column(name = "document_number", nullable = false, updatable = false)
    Byte documentNumber;
    /**
     * ссылка на свою же запись для операции REVERSE - возврат денег в случае неудачной транзакции
     * original - это айди записи, которую мы реверсим
     * */
    @JoinColumn(name = "original_id", unique = true, updatable = false)
    @OneToOne(fetch = FetchType.LAZY)
    Transaction original;
}
