package dev.rynwllngtn.agorabank.domain.user.controller;

import dev.rynwllngtn.agorabank.domain.user.dto.UserCreateRequestDTO;
import dev.rynwllngtn.agorabank.domain.user.dto.UserResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(
        name = "Endpoints CRUD REST API para User"
)
@RequestMapping(value = "/users")
public interface UserControllerAPI {

    @Operation(
            summary = "Rota para leitura de User pelo ID"
    )
    @GetMapping(value = "/{id}")
    ResponseEntity<UserResponseDTO> findById(@PathVariable UUID id);

    @Operation(
            summary = "Rota para criação de novo User"
    )
    @PostMapping
    ResponseEntity<UserResponseDTO> insert(@RequestBody UserCreateRequestDTO userCreateRequestDTO);

    @Operation(
            summary = "Rota para desativação de User pelo ID"
    )
    @PatchMapping(value = "/{id}/deactivate")
    ResponseEntity<UserResponseDTO> deactivate(@PathVariable UUID id);

    @Operation(
            summary = "Rota para reativação de User pelo ID"
    )
    @PatchMapping(value = "/{id}/reactivate")
    ResponseEntity<UserResponseDTO> reactivate(@PathVariable UUID id);

}