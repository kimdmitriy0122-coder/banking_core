package org.example.banking_core.domain.mapper;

import org.example.banking_core.domain.entity.Client;
import org.example.banking_core.presentation.dto.ClientCreateRequestDto;
import org.example.banking_core.presentation.dto.ClientResponseDto;
import org.mapstruct.Mapper;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    Client toClient(ClientCreateRequestDto dto);
    ClientResponseDto toClientResponseDto(Client client);
    default Page<ClientResponseDto> toPageClientResponseDto(Page<Client> clients){
        return clients.map(this::toClientResponseDto);
    }

}
