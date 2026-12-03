package org.example.banking_core.domain.repository;

import org.example.banking_core.domain.entity.Owner;
import org.example.banking_core.domain.type.OwnerStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OwnerRepository
        extends JpaRepository<Owner, UUID> {

    Optional<Owner> findByExternalCustomerId(UUID externalCustomerId);

    boolean existsByExternalCustomerId(UUID externalCustomerId);

    List<Owner> findAllByStatus(OwnerStatus status);
}