package dev.rynwllngtn.agorabank.domain.user.dto;

import java.time.LocalDate;

public record UserCreateRequestDTO(
        String cpf,
        String password,
        String userName,
        LocalDate birthDate
) {}