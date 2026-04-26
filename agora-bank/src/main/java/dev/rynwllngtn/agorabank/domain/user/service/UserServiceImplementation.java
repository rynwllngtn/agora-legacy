package dev.rynwllngtn.agorabank.domain.user.service;

import dev.rynwllngtn.agorabank.domain.user.User;
import dev.rynwllngtn.agorabank.domain.user.UserMapper;
import dev.rynwllngtn.agorabank.domain.user.UserRepository;
import dev.rynwllngtn.agorabank.domain.user.dto.UserCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.user.dto.UserResponseDTO;
import dev.rynwllngtn.agorabank.infrastructure.exceptions.database.DatabaseException.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public User findById(UUID id) {
        Optional<User> user = userRepository.findById(id);
        return user.orElseThrow(
                () -> new ResourceNotFoundException(User.class, id));
    }

    @Override
    public User findReferenceById(UUID id) {
        try {
            return userRepository.getReferenceById(id);
        }
        catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(User.class, id);
        }
    }

    @Override
    public UserResponseDTO getResponseById(UUID id) {
        Optional<UserResponseDTO> userResponseDTO = userRepository.getResponseById(id);
        return userResponseDTO.orElseThrow(
                () -> new ResourceNotFoundException(User.class, id));
    }

    @Override
    public UserResponseDTO insert(UserCreateRequestDTO createRequestDTO) {
        User user = userMapper.toEntity(createRequestDTO);
        user = userRepository.save(user);
        return userMapper.toResponseDTO(user);
    }

    @Override
    public UserResponseDTO deactivate(UUID id) {
        User user = findById(id);
        user.deactivate();
        user = userRepository.save(user);
        return userMapper.toResponseDTO(user);
    }

    @Override
    public UserResponseDTO reactivate(UUID id) {
        User user = findById(id);
        user.reactivate();
        user = userRepository.save(user);
        return userMapper.toResponseDTO(user);
    }

}