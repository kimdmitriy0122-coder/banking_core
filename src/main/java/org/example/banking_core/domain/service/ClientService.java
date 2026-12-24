package org.example.banking_core.domain.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.Client;
import org.example.banking_core.domain.exception.ClientNotFoundException;
import org.example.banking_core.domain.mapper.ClientMapper;
import org.example.banking_core.domain.repository.ClientRepository;
import org.example.banking_core.domain.service.transaction.ClientServiceTransaction;
import org.example.banking_core.domain.type.ClientStatus;
import org.example.banking_core.presentation.dto.ClientCreateRequestDto;
import org.example.banking_core.presentation.dto.ClientResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor(access = AccessLevel.PRIVATE)
public class ClientService {
    ClientRepository clientRepository;
    ClientMapper clientMapper;
    ClientServiceTransaction clientServiceTransaction;

    public URI createClient(ClientCreateRequestDto dto) {
        Client client = clientMapper.toClient(dto);
        clientServiceTransaction.createClient(client);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(client.getId())
                .toUri();
        return location;
    }

    public ClientResponseDto findClientById(UUID id) {
        Client client = clientRepository
                .findById(id)
                .orElseThrow(() -> new ClientNotFoundException("not found"));
        return clientMapper.toClientResponseDto(client);
    }

    public Page<ClientResponseDto> findAllClients(int page, int size) {
        Page<Client> clientPage = clientRepository
                .findAll(PageRequest.of(page, size));
        return clientMapper.toPageClientResponseDto(clientPage);
    }

    public ClientResponseDto changeStatusClient(UUID id, ClientStatus status) {
        return clientMapper.toClientResponseDto(
                clientServiceTransaction.changeStatusClient(id, status)
        );
    }
}
