package dev.rynwllngtn.agoramarket.domain.listing;

import dev.rynwllngtn.agoramarket.domain.listing.dto.ListingCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.listing.dto.ListingResponseDTO;
import dev.rynwllngtn.agoramarket.domain.product.Product;
import dev.rynwllngtn.agoramarket.domain.seller.Seller;
import org.springframework.stereotype.Component;

@Component
public class ListingMapper {

    public ListingResponseDTO toResponseDTO(Listing listing) {
        return new ListingResponseDTO(listing.getId(),
                                      listing.getSeller().getName(),
                                      listing.getProduct().getName(),
                                      listing.getStock(),
                                      listing.getPrice(),
                                      listing.getStatus());
    }

    public Listing toEntity(ListingCreateRequestDTO createRequestDTO, Seller seller, Product product) {
        return new Listing(seller,
                           product,
                           createRequestDTO.stock(),
                           createRequestDTO.price());
    }

}