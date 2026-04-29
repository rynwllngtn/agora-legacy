package dev.rynwllngtn.agoramarket.domain.seller.dto;

import dev.rynwllngtn.agoramarket.domain.seller.enums.SellerStatus;

import java.util.UUID;

public record SellerResponseDTO(
        UUID id,
        UUID ownerId,
        String name,
        SellerStatus status
) {}