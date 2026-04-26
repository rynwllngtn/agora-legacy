package dev.rynwllngtn.agoramarket.domain.listing.dto;

import dev.rynwllngtn.agoramarket.domain.listing.ListingStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record ListingResponseDTO(
        UUID id,
        String seller,
        String product,
        int stock,
        BigDecimal price,
        ListingStatus status
) {}