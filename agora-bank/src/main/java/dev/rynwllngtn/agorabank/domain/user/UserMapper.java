package dev.rynwllngtn.agorabank.domain.user;

import dev.rynwllngtn.agorabank.domain.user.dto.UserCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.user.dto.UserResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponseDTO toResponseDTO(User user) {
        return new UserResponseDTO(user.getId(),
                                   user.getUserName(),
                                   user.getBirthDate(),
                                   user.getStatus());
    }

    public User toEntity(UserCreateRequestDTO createRequestDTO) {
        return new User(createRequestDTO.cpf(),
                        createRequestDTO.password(),
                        createRequestDTO.userName(),
                        createRequestDTO.birthDate());
    }

}