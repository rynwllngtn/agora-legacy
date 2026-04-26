package dev.rynwllngtn.agoramarket.domain.product.dto;

import java.util.UUID;

public record ProductResponseDTO(
        UUID id,
        String name,
        String description
) {}