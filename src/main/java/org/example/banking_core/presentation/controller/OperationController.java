package org.example.banking_core.presentation.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.service.OperationService;
import org.example.banking_core.presentation.dto.OperationRequestDto;
import org.example.banking_core.presentation.dto.OperationResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/operations")
@RequiredArgsConstructor(access = AccessLevel.PACKAGE)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class OperationController {
    OperationService operationService;

    @PostMapping
    public ResponseEntity<Void> createOperation(@RequestBody @Valid OperationRequestDto dto){
        return ResponseEntity
                .created(operationService.createOperation(dto))
                .build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<OperationResponseDto> getOperation(@PathVariable UUID id){
        return ResponseEntity
                .ok(operationService.getOperation(id));
    }

    @GetMapping
    public Page<OperationResponseDto> findAllOperations(@RequestParam @PositiveOrZero int page,
                                                        @RequestParam @Positive @Max(100) int size){
        return operationService.findAllOperations(page, size);
    }
    /*
     * изменение статуса операции только согласно бизнес логике
     * не прямое изменение
     * */
}
