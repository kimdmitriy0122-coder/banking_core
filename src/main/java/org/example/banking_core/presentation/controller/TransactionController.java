package org.example.banking_core.presentation.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.service.TransactionService;
import org.example.banking_core.presentation.dto.TransactionRequestDto;
import org.example.banking_core.presentation.dto.TransactionResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequestMapping("/api/v1/transactions")
public class TransactionController {
    TransactionService transactionService;

    @PostMapping
    public ResponseEntity<Void>  createTransaction(
            @RequestBody @Valid TransactionRequestDto dto){
        return ResponseEntity
                .created(transactionService.createTransaction(dto))
                .build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponseDto> getTransactionById(@PathVariable UUID id){
        return ResponseEntity
                .ok(transactionService.getTransactionById(id));
    }

    @GetMapping()
    public Page<TransactionResponseDto> getAllTransactions(@RequestParam @PositiveOrZero int page,
                                                           @RequestParam @Positive int size){
        return transactionService.getAllTransactions(page, size);
    }

    @GetMapping("/operation/{operation_id}")
    public Page<TransactionResponseDto> getAllTransactionsByOperationId(@PathVariable(value = "operation_id") UUID operationId,
                                                                        @RequestParam @PositiveOrZero int page,
                                                                        @RequestParam @Positive int size
                                                                        ){
        return transactionService.getAllTransactionsByOperationId(operationId, page, size);
    }

}
