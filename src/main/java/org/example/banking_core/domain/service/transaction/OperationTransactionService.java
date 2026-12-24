package org.example.banking_core.domain.service.transaction;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.Operation;
import org.example.banking_core.domain.repository.OperationRepository;
import org.example.banking_core.domain.type.OperationStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OperationTransactionService {
    OperationRepository operationRepository;

    @Transactional
    public void createOperation(Operation operation) {
        operation.setOperationStatus(OperationStatus.CREATED);
        operationRepository.saveAndFlush(operation);
    }

}
