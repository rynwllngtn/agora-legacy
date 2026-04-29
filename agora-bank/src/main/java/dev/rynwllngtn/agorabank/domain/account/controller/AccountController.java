package dev.rynwllngtn.agorabank.domain.account.controller;

import dev.rynwllngtn.agorabank.domain.account.dto.AccountCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.AccountResponseDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.DepositRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.WithdrawalRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class AccountController implements AccountControllerAPI {

    private final AccountService accountService;

    @Override
    public ResponseEntity<AccountResponseDTO> findById(UUID id) {
        AccountResponseDTO responseDTO = accountService.getResponseById(id);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Override
    public ResponseEntity<AccountResponseDTO> insert(AccountCreateRequestDTO accountCreateRequestDTO) {
        AccountResponseDTO responseDTO = accountService.insert(accountCreateRequestDTO);
        URI uri = ServletUriComponentsBuilder.
                  fromCurrentRequest().
                  path("/{id}").
                  buildAndExpand(responseDTO.id()).
                  toUri();

        return ResponseEntity.created(uri).body(responseDTO);
    }

    @Override
    public ResponseEntity<AccountResponseDTO> deposit(UUID id, DepositRequestDTO depositRequestDTO) {
        AccountResponseDTO responseDTO = accountService.deposit(id,depositRequestDTO);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Override
    public ResponseEntity<AccountResponseDTO> withdrawal(UUID id, WithdrawalRequestDTO withdrawalRequestDTO) {
        AccountResponseDTO responseDTO = accountService.withdrawal(id,withdrawalRequestDTO);
        return ResponseEntity.ok().body(responseDTO);
    }

}