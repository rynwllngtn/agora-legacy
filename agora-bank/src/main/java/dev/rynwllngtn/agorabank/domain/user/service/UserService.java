package dev.rynwllngtn.agorabank.domain.user.service;

import dev.rynwllngtn.agorabank.domain.user.User;
import dev.rynwllngtn.agorabank.domain.user.dto.UserCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.user.dto.UserResponseDTO;

import java.util.UUID;

public interface UserService {

    User findById(UUID id);
    User findReferenceById(UUID id);
    UserResponseDTO getResponseById(UUID id);

    UserResponseDTO insert(UserCreateRequestDTO createRequestDTO);

    UserResponseDTO deactivate(UUID id);
    UserResponseDTO reactivate(UUID id);

}