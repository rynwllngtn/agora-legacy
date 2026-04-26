package dev.rynwllngtn.agorabank.domain.account.service;

import dev.rynwllngtn.agorabank.domain.account.Account;
import dev.rynwllngtn.agorabank.domain.account.AccountMapper;
import dev.rynwllngtn.agorabank.domain.account.AccountRepository;
import dev.rynwllngtn.agorabank.domain.account.dto.AccountCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.AccountResponseDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.DepositRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.WithdrawalRequestDTO;
import dev.rynwllngtn.agorabank.domain.user.User;
import dev.rynwllngtn.agorabank.infrastructure.exceptions.database.DatabaseException.ResourceNotFoundException;
import dev.rynwllngtn.agorabank.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class AccountServiceImplementation implements AccountService {

    private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;
    private final UserService userService;

    @Override
    public Account findById(UUID id) {
        Optional<Account> account = accountRepository.findById(id);
        return account.orElseThrow(
                () -> new ResourceNotFoundException(Account.class, id));
    }

    @Override
    public AccountResponseDTO getResponseById(UUID id) {
        Optional<AccountResponseDTO> accountResponseDTO = accountRepository.getResponseById(id);
        return accountResponseDTO.orElseThrow(
                () -> new ResourceNotFoundException(Account.class, id));
    }

    @Override
    public AccountResponseDTO insert(AccountCreateRequestDTO createRequestDTO) {
        User holder = userService.findReferenceById(createRequestDTO.holder());
        Account account = accountMapper.toEntity(createRequestDTO,
                                                 holder);

        account = accountRepository.save(account);
        return accountMapper.toResponseDTO(account);
    }

    @Override
    public AccountResponseDTO deposit(UUID id, DepositRequestDTO depositRequestDTO) {
        Account account = findById(id);
        account.deposit(depositRequestDTO.amount());
        account = accountRepository.save(account);
        return accountMapper.toResponseDTO(account);
    }

    @Override
    public AccountResponseDTO withdrawal(UUID id, WithdrawalRequestDTO withdrawalRequestDTO) {
        Account account = findById(id);
        account.withdrawal(withdrawalRequestDTO.amount());
        account = accountRepository.save(account);
        return accountMapper.toResponseDTO(account);
    }

}