package dev.rynwllngtn.agoramarket.domain.listing.controller;

import dev.rynwllngtn.agoramarket.domain.listing.dto.ListingCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.listing.dto.ListingResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(
        name = "Endpoints CRUD REST API para Listing"
)
@RequestMapping(value = "/listings")
public interface ListingControllerAPI {

    @Operation(
            summary = "Rota para leitura de Listing pelo ID"
    )
    @GetMapping(value = "/{id}")
    ResponseEntity<ListingResponseDTO> findById(@PathVariable UUID id);

    @Operation(
            summary = "Rota para criação de novo Listing"
    )
    @PostMapping
    ResponseEntity<ListingResponseDTO> insert(@Valid @RequestBody ListingCreateRequestDTO createRequestDTO);

    @Operation(
            summary = "Rota para abrir um Listing pelo seu ID"
    )
    @PatchMapping(value = "/{id}/open")
    ResponseEntity<ListingResponseDTO> open(@PathVariable UUID id);

    @Operation(
            summary = "Rota para fechar um Listing pelo seu ID"
    )
    @PatchMapping(value = "/{id}/close")
    ResponseEntity<ListingResponseDTO> close(@PathVariable UUID id);

}