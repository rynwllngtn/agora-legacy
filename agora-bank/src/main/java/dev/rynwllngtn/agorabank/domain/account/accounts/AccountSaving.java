package dev.rynwllngtn.agorabank.domain.account.accounts;

import dev.rynwllngtn.agorabank.domain.account.Account;
import dev.rynwllngtn.agorabank.domain.user.User;
import dev.rynwllngtn.agorabank.domain.account.enums.AccountType;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor
@Entity
@DiscriminatorValue("SAVING")
public class AccountSaving extends Account {

    public AccountSaving(User holder, BigDecimal balance, BigDecimal transferLimit, BigDecimal transferLimitCap) {
        super(holder, balance, transferLimit, transferLimitCap);
        this.accountType = AccountType.SAVING;
    }

}