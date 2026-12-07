package org.example.banking_core.domain.repository;

import org.example.banking_core.domain.entity.Client;
import org.example.banking_core.domain.type.ClientStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientRepository
        extends JpaRepository<Client, UUID> {

    Optional<Client> findByExternalCustomerId(UUID externalCustomerId);

    boolean existsByExternalCustomerId(UUID externalCustomerId);

    List<Client> findAllByStatus(ClientStatus status);
}