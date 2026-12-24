package org.example.banking_core.domain.mapper;

import org.example.banking_core.domain.entity.Account;
import org.example.banking_core.presentation.dto.AccountCreateRequestDto;
import org.example.banking_core.presentation.dto.AccountResponseDto;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    Account toAccount(AccountCreateRequestDto dto);
    AccountResponseDto toAccountResponseDto(Account account);
    default Page<AccountResponseDto> toAccountResponseDtoPage(Page<Account> accountPage){
        return accountPage.map(this::toAccountResponseDto);
    }
}
