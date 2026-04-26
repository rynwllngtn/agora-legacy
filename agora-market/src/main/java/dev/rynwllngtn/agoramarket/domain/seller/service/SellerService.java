package dev.rynwllngtn.agoramarket.domain.seller.service;

import dev.rynwllngtn.agoramarket.domain.seller.Seller;
import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerResponseDTO;

import java.util.UUID;

public interface SellerService {

    Seller findById(UUID id);
    SellerResponseDTO getResponseById(UUID id);

    SellerResponseDTO insert(SellerCreateRequestDTO createRequestDTO);

    SellerResponseDTO deactivate(UUID id);
    SellerResponseDTO reactivate(UUID id);

}