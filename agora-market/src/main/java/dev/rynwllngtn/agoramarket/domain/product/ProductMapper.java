package dev.rynwllngtn.agoramarket.domain.product;

import dev.rynwllngtn.agoramarket.domain.product.dto.ProductCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.product.dto.ProductResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponseDTO toResponseDTO(Product product) {
        return new ProductResponseDTO(product.getId(),
                                      product.getName(),
                                      product.getDescription());
    }

    public Product toEntity(ProductCreateRequestDTO createRequestDTO) {
        return new Product(createRequestDTO.name(),
                           createRequestDTO.description());
    }

}