package dev.rynwllngtn.agoramarket.domain.product.controller;

import dev.rynwllngtn.agoramarket.domain.product.dto.ProductCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.product.dto.ProductResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(
        name = "Endpoints CRUD REST API para Product"
)
@RequestMapping(value = "/products")
public interface ProductControllerAPI {

    @Operation(
            summary = "Rota para leitura de Comment pelo ID"
    )
    @GetMapping(value = "/{id}")
    ResponseEntity<ProductResponseDTO> findById(@PathVariable UUID id);

    @Operation(
            summary = "Rota para criação de novo Product"
    )
    @PostMapping
    ResponseEntity<ProductResponseDTO> insert(@Valid @RequestBody ProductCreateRequestDTO createRequestDTO);

}