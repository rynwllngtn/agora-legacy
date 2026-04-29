package dev.rynwllngtn.agorabank.domain.account.dto;

import dev.rynwllngtn.agorabank.domain.account.enums.AccountType;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountCreateRequestDTO(
        UUID holder,
        BigDecimal balance,
        BigDecimal transferLimit,
        BigDecimal transferLimitCap,
        AccountType accountType
) {}