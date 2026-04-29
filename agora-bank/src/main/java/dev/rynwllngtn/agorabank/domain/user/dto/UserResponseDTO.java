package dev.rynwllngtn.agorabank.domain.user.dto;

import dev.rynwllngtn.agorabank.domain.user.enums.UserStatus;

import java.time.LocalDate;
import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String userName,
        LocalDate birthDate,
        UserStatus status
) {}