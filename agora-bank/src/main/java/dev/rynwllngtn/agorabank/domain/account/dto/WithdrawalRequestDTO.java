package dev.rynwllngtn.agorabank.domain.account.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record WithdrawalRequestDTO(
        @Positive
        @NotNull
        BigDecimal amount
) {}