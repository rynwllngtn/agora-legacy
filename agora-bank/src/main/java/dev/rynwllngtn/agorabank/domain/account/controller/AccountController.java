package dev.rynwllngtn.agorabank.domain.account.controller;

import dev.rynwllngtn.agorabank.domain.account.dto.AccountCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.AccountResponseDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.DepositRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.WithdrawalRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/accounts")
public class AccountController {

    private final AccountService accountService;

    @GetMapping(value = "/{id}")
    public ResponseEntity<AccountResponseDTO> findById(@PathVariable UUID id) {
        AccountResponseDTO responseDTO = accountService.getResponseById(id);
        return ResponseEntity.ok().body(responseDTO);
    }

    @PostMapping
    public ResponseEntity<AccountResponseDTO> insert(@RequestBody AccountCreateRequestDTO accountCreateRequestDTO) {
        AccountResponseDTO responseDTO = accountService.insert(accountCreateRequestDTO);
        URI uri = ServletUriComponentsBuilder.
                  fromCurrentRequest().
                  path("/{id}").
                  buildAndExpand(responseDTO.id()).
                  toUri();

        return ResponseEntity.created(uri).body(responseDTO);
    }

    @PostMapping(value = "/{id}/deposit")
    public ResponseEntity<AccountResponseDTO> deposit(@PathVariable UUID id, @RequestBody DepositRequestDTO depositRequestDTO) {
        AccountResponseDTO responseDTO = accountService.deposit(id,depositRequestDTO);
        return ResponseEntity.ok().body(responseDTO);
    }

    @PostMapping(value = "/{id}/withdrawal")
    public ResponseEntity<AccountResponseDTO> withdrawal(@PathVariable UUID id, @RequestBody WithdrawalRequestDTO withdrawalRequestDTO) {
        AccountResponseDTO responseDTO = accountService.withdrawal(id,withdrawalRequestDTO);
        return ResponseEntity.ok().body(responseDTO);
    }

}