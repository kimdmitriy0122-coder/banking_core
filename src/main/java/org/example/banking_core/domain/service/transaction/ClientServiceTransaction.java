package org.example.banking_core.domain.service.transaction;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.Client;
import org.example.banking_core.domain.exception.ClientNotFoundException;
import org.example.banking_core.domain.exception.InvalidClientStatusTransitionException;
import org.example.banking_core.domain.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.example.banking_core.domain.type.ClientStatus;

import java.util.UUID;

@Service
@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ClientServiceTransaction {
    ClientRepository clientRepository;

    @Transactional
    public void createClient(Client client) {
        clientRepository.saveAndFlush(client);
    }

    @Transactional
    public Client changeStatusClient(UUID id, ClientStatus status) {
        Client client = clientRepository
                .findById(id)
                .orElseThrow(() -> new ClientNotFoundException("Client with id " + id + " not found"));
        if(client.getClientStatus().equals(status)){
            throw new InvalidClientStatusTransitionException("new status is already in use");
        } else if (
                (client.getClientStatus().equals(ClientStatus.ACTIVE) &&
                        (status.equals(ClientStatus.CLOSED) || status.equals(ClientStatus.BLOCKED))
                ) ||
                        (client.getClientStatus().equals(ClientStatus.BLOCKED) &&
                                (status.equals(ClientStatus.CLOSED) || status.equals(ClientStatus.ACTIVE))
                        )
                || (client.getClientStatus().equals(ClientStatus.CLOSED) && status.equals(ClientStatus.ACTIVE))
        ){
            client.setClientStatus(status);
            clientRepository.saveAndFlush(client);
        }
        else {
            throw new InvalidClientStatusTransitionException("unrecognized status");
        }

        return client;
    }
}
