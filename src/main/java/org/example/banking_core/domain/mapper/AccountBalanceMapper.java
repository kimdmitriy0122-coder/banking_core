package org.example.banking_core.domain.mapper;

import org.example.banking_core.domain.entity.AccountBalance;
import org.example.banking_core.presentation.dto.AccountBalanceResponseDto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountBalanceMapper {
    AccountBalanceResponseDto toAccountBalanceResponseDto(AccountBalance accountBalance);

}
