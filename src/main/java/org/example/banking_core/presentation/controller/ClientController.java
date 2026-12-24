package org.example.banking_core.presentation.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.banking_core.domain.service.ClientService;
import org.example.banking_core.domain.type.ClientStatus;
import org.example.banking_core.presentation.dto.ClientCreateRequestDto;
import org.example.banking_core.presentation.dto.ClientResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RequiredArgsConstructor(access = AccessLevel.PROTECTED)
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RestController
@RequestMapping("/api/v1/clients")
public class ClientController {
    ClientService clientService;

    @PostMapping
    public ResponseEntity<Void> createClient(
            @RequestBody @Valid ClientCreateRequestDto dto){
        URI location = clientService.createClient(dto);
        return ResponseEntity
                .created(location)
                .build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClientResponseDto> getClient(@PathVariable UUID id){
        return ResponseEntity
                .ok(clientService.findClientById(id));
    }

    @GetMapping
    public Page<ClientResponseDto> getClientList(
            @RequestParam @PositiveOrZero int page,
            @RequestParam @Positive @Max(100) int size
    ){
        return clientService.findAllClients(page, size);
    }

    @PatchMapping("/{id}/change_status")
    public ResponseEntity<ClientResponseDto> changeStatusClient(@RequestParam ClientStatus status,
                                                                @PathVariable UUID id){
        return ResponseEntity.ok(
                clientService.changeStatusClient(id, status));

    }
}
