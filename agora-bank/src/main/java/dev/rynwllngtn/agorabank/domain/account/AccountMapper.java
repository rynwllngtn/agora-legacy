package dev.rynwllngtn.agorabank.domain.account;

import dev.rynwllngtn.agorabank.domain.account.accounts.AccountChecking;
import dev.rynwllngtn.agorabank.domain.account.accounts.AccountSaving;
import dev.rynwllngtn.agorabank.domain.account.dto.AccountCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.account.dto.AccountResponseDTO;
import dev.rynwllngtn.agorabank.domain.user.User;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {

    public AccountResponseDTO toResponseDTO(Account account) {
        return new AccountResponseDTO(account.getId(),
                                      account.getBalance(),
                                      account.getTransferLimit(),
                                      account.getTransferLimitCap(),
                                      account.getAccountType());
    }

    public Account toEntity(AccountCreateRequestDTO createRequestDTO, User holder) {
        return switch (createRequestDTO.accountType()) {
            case CHECKING -> new AccountChecking(holder,
                                                 createRequestDTO.balance(),
                                                 createRequestDTO.transferLimit(),
                                                 createRequestDTO.transferLimitCap());

            case SAVING -> new AccountSaving(holder,
                                             createRequestDTO.balance(),
                                             createRequestDTO.transferLimit(),
                                             createRequestDTO.transferLimitCap());

            case NONE -> null;
        };
    }

}