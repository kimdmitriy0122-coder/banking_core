package org.example.banking_core.domain.mapper;

import org.example.banking_core.domain.entity.Operation;
import org.example.banking_core.presentation.dto.OperationRequestDto;
import org.example.banking_core.presentation.dto.OperationResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.springframework.data.domain.Page;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface OperationMapper {

    Operation toOperation(OperationRequestDto dto);

    @Mapping(target = "initializerId", source = "initiator.id")
    OperationResponseDto toOperationResponse(Operation operation);

    default Page<OperationResponseDto> toPageOperationResponseDto(Page<Operation> operations){
        return operations.map(this::toOperationResponse);
    }
}
