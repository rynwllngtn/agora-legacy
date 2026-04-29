package dev.rynwllngtn.agoramarket.domain.seller.controller;

import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(
        name = "Endpoints CRUD REST API para Seller"
)
@RequestMapping(value = "/sellers")
public interface SellerControllerAPI {

    @Operation(
            summary = "Rota para leitura de Seller pelo ID"
    )
    @GetMapping(value = "/{id}")
    ResponseEntity<SellerResponseDTO> findById(@PathVariable UUID id);

    @Operation(
            summary = "Rota para criação de novo Seller"
    )
    @PostMapping
    ResponseEntity<SellerResponseDTO> insert(@RequestBody @Valid SellerCreateRequestDTO createRequestDTO);

    @Operation(
            summary = "Rota para desativar um Seller pelo seu ID"
    )
    @PatchMapping(value = "/{id}/deactivate")
    ResponseEntity<SellerResponseDTO> deactivate(@PathVariable UUID id);

    @Operation(
            summary = "Rota para reativar um Seller pelo seu ID"
    )
    @PatchMapping(value = "/{id}/reactivate")
    ResponseEntity<SellerResponseDTO> reactivate(@PathVariable UUID id);

}