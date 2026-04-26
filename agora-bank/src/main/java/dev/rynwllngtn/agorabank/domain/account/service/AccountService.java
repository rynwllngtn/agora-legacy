package dev.rynwllngtn.agorabank.domain.account.service;

import dev.rynwllngtn.agorabank.domain.account.Account;
import dev.rynwllngtn.agorabank.domain.account.dto.AccountCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.AccountResponseDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.DepositRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.WithdrawalRequestDTO;
import dev.rynwllngtn.agorabank.dtos.account.*;

import java.util.UUID;

public interface AccountService {

    Account findById(UUID id);
    AccountResponseDTO getResponseById(UUID id);

    AccountResponseDTO insert(AccountCreateRequestDTO createRequestDTO);

    AccountResponseDTO deposit(UUID id, DepositRequestDTO depositRequestDTO);
    AccountResponseDTO withdrawal(UUID id, WithdrawalRequestDTO withdrawalRequestDTO);

}