package org.example.banking_core.domain.service.transaction;


import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.Transaction;
import org.example.banking_core.domain.repository.TransactionRepository;
import org.example.banking_core.domain.type.TransactionStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
public class TransactionTransactService {
    TransactionRepository transactionRepository;

    @Transactional
    public void createTransaction(Transaction transaction){
        transaction.setTransactionStatus(TransactionStatus.CREATED);
        transactionRepository.saveAndFlush(transaction);
    }
}
