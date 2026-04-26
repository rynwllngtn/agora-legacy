package dev.rynwllngtn.agoramarket.domain.product.service;

import dev.rynwllngtn.agoramarket.domain.product.Product;
import dev.rynwllngtn.agoramarket.domain.product.dto.ProductCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.product.dto.ProductResponseDTO;

import java.util.UUID;

public interface ProductService {

    Product findById(UUID id);
    ProductResponseDTO getResponseById(UUID id);

    ProductResponseDTO insert(ProductCreateRequestDTO createRequestDTO);

}