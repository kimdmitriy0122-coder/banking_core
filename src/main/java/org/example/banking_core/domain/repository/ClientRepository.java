package org.example.banking_core.domain.repository;

import org.example.banking_core.domain.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClientRepository
        extends JpaRepository<Client, UUID> {

}