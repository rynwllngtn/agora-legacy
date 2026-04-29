package dev.rynwllngtn.agorabank.domain.account.controller;

import dev.rynwllngtn.agorabank.domain.account.dto.AccountCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.AccountResponseDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.DepositRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.WithdrawalRequestDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(
        name = "Endpoints CRUD REST API para Account"
)
@RequestMapping(value = "/accounts")
public interface AccountControllerAPI {

    @Operation(
            summary = "Rota para leitura de Account pelo ID"
    )
    @GetMapping(value = "/{id}")
    ResponseEntity<AccountResponseDTO> findById(@PathVariable UUID id);

    @Operation(
            summary = "Rota para criação de nova Account"
    )
    @PostMapping
    ResponseEntity<AccountResponseDTO> insert(@RequestBody AccountCreateRequestDTO accountCreateRequestDTO);

    @Operation(
            summary = "Rota para deposito em Account pelo ID"
    )
    @PostMapping(value = "/{id}/deposit")
    ResponseEntity<AccountResponseDTO> deposit(@PathVariable UUID id, @RequestBody DepositRequestDTO depositRequestDTO);

    @Operation(
            summary = "Rota para saque em Account pelo ID"
    )
    @PostMapping(value = "/{id}/withdrawal")
    ResponseEntity<AccountResponseDTO> withdrawal(@PathVariable UUID id, @RequestBody WithdrawalRequestDTO withdrawalRequestDTO);

}