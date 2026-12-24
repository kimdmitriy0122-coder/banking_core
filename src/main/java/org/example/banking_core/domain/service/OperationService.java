package org.example.banking_core.domain.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.Operation;
import org.example.banking_core.domain.entity.User;
import org.example.banking_core.domain.exception.OperationNotFoundException;
import org.example.banking_core.domain.exception.UserNotFoundException;
import org.example.banking_core.domain.mapper.OperationMapper;
import org.example.banking_core.domain.repository.OperationRepository;
import org.example.banking_core.domain.repository.UserRepository;
import org.example.banking_core.domain.service.transaction.OperationTransactionService;
import org.example.banking_core.presentation.dto.OperationRequestDto;
import org.example.banking_core.presentation.dto.OperationResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@Service
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OperationService {
    OperationRepository operationRepository;
    OperationMapper operationMapper;
    OperationTransactionService operationTransactionService;
    UserRepository userRepository;

    public URI createOperation(OperationRequestDto dto){
        User user = userRepository
                .findById(dto.initializerId())
                .orElseThrow(
                        () -> new UserNotFoundException("no such user with id " + dto.initializerId()));
        Operation operation = operationMapper.toOperation(dto);
        operation.setInitiator(user);
        operationTransactionService.createOperation(operation);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(operation.getId())
                .toUri();
        return location;
    }

    public OperationResponseDto getOperation(UUID id){
        Operation operation = operationRepository.findById(id).orElseThrow(
                () -> new OperationNotFoundException("no such operation with id " + id));
        return operationMapper.toOperationResponse(operation);
    }

    public Page<OperationResponseDto> findAllOperations(int page, int size){
        Page<Operation> operationPage = operationRepository.findAll(PageRequest.of(page, size));
        return operationMapper.toPageOperationResponseDto(operationPage);
    }

}
