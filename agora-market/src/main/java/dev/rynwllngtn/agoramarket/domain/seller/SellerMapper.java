package dev.rynwllngtn.agoramarket.domain.seller;

import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class SellerMapper {

    public SellerResponseDTO toResponseDTO(Seller seller) {
        return new SellerResponseDTO(seller.getId(),
                                     seller.getOwnerId(),
                                     seller.getName(),
                                     seller.getStatus());
    }

    public Seller toEntity(SellerCreateRequestDTO createRequestDTO) {
        return new Seller(createRequestDTO.owner(),
                          createRequestDTO.name());
    }

}