package dev.rynwllngtn.agoramarket.domain.listing.service;

import dev.rynwllngtn.agoramarket.domain.listing.Listing;
import dev.rynwllngtn.agoramarket.domain.listing.dto.ListingCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.listing.dto.ListingResponseDTO;

import java.util.UUID;

public interface ListingService {

    Listing findById(UUID id);
    ListingResponseDTO getResponseById(UUID id);

    ListingResponseDTO insert(ListingCreateRequestDTO createRequestDTO);

    ListingResponseDTO open(UUID id);
    ListingResponseDTO close(UUID id);

}