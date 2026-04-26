package dev.rynwllngtn.agorabank.domain.account.dto;

import dev.rynwllngtn.agorabank.domain.account.AccountType;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountResponseDTO(
        UUID id,
        BigDecimal balance,
        BigDecimal transferLimit,
        BigDecimal transferLimitCap,
        AccountType accountType
) {}