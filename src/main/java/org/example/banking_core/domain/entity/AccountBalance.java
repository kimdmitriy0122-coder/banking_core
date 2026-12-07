package org.example.banking_core.domain.entity;

import jakarta.persistence.*;

import java.util.UUID;

@Table(name = "account_balances")
@Entity
public class AccountBalance {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;
}
