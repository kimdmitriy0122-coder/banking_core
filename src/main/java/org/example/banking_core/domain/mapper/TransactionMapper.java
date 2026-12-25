package org.example.banking_core.domain.mapper;

import org.example.banking_core.domain.entity.Transaction;
import org.example.banking_core.presentation.dto.TransactionRequestDto;
import org.example.banking_core.presentation.dto.TransactionResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    @Mapping(target = "operation", ignore = true)
    @Mapping(target = "original", ignore = true)
    Transaction toTransaction(TransactionRequestDto dto);

    @Mapping(target = "operationId", source = "operation.id")
    @Mapping(target = "originalId", source = "original.id")
    TransactionResponseDto toTransactionResponseDto(Transaction transaction);

    default Page<TransactionResponseDto> toTransactionResponseDtoPage(Page<Transaction> transactions) {
        return transactions.map(this::toTransactionResponseDto);
    }
}
