package org.example.banking_core.domain.service;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.entity.Transaction;
import org.example.banking_core.domain.exception.TransactionNotFoundException;
import org.example.banking_core.domain.mapper.TransactionMapper;
import org.example.banking_core.domain.repository.TransactionRepository;
import org.example.banking_core.domain.service.transaction.TransactionTransactService;
import org.example.banking_core.presentation.dto.TransactionRequestDto;
import org.example.banking_core.presentation.dto.TransactionResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@Service
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TransactionService {
    TransactionRepository transactionRepository;
    TransactionMapper transactionMapper;
    TransactionTransactService transactionTransactService;

    public URI createTransaction(TransactionRequestDto dto){
        Transaction transaction = transactionMapper.toTransaction(dto);
        transactionTransactService.createTransaction(transaction);
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(transaction.getId())
                .toUri();
        return location;
    }

    public TransactionResponseDto getTransactionById(UUID id){
        return transactionMapper.toTransactionResponseDto(
                transactionRepository.findById(id).orElseThrow(() -> new TransactionNotFoundException("no such transaction with id " + id)));
    }

    public Page<TransactionResponseDto> getAllTransactions(int page, int size){
        Page<Transaction> transactionPage = transactionRepository
                .findAll(PageRequest.of(page, size));
        return transactionMapper.toTransactionResponseDtoPage(transactionPage);
    }

    public Page<TransactionResponseDto> getAllTransactionsByOperationId(UUID operationId, int page, int size){
        Page<Transaction> transactionPage = transactionRepository
                .findAllByOperationId(operationId, PageRequest.of(page, size));
        return transactionMapper.toTransactionResponseDtoPage(transactionPage);
    }
}
