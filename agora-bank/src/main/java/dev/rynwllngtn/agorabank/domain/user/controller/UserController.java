package dev.rynwllngtn.agorabank.domain.user.controller;

import dev.rynwllngtn.agorabank.domain.user.dto.UserCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.user.dto.UserResponseDTO;
import dev.rynwllngtn.agorabank.domain.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class UserController implements UserControllerAPI {

    private final UserService userService;

    @Override
    public ResponseEntity<UserResponseDTO> findById(UUID id) {
        UserResponseDTO responseDTO = userService.getResponseById(id);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Override
    public ResponseEntity<UserResponseDTO> insert(UserCreateRequestDTO userCreateRequestDTO) {
        UserResponseDTO responseDTO = userService.insert(userCreateRequestDTO);
        URI uri = ServletUriComponentsBuilder.
                  fromCurrentRequest().
                  path("/{id}").
                  buildAndExpand(responseDTO.id()).
                  toUri();

        return ResponseEntity.created(uri).body(responseDTO);
    }

    @Override
    public ResponseEntity<UserResponseDTO> deactivate(UUID id) {
        UserResponseDTO responseDTO = userService.deactivate(id);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Override
    public ResponseEntity<UserResponseDTO> reactivate(UUID id) {
        UserResponseDTO responseDTO  = userService.reactivate(id);
        return ResponseEntity.ok().body(responseDTO);
    }

}