package dev.rynwllngtn.agoramarket.domain.product;

import dev.rynwllngtn.agoramarket.domain.product.dto.ProductResponseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    @Query(value = """
                   SELECT NEW dev.rynwllngtn.agoramarket.dtos.product.ProductResponseDTO(p.id, p.name, p.description)
                   FROM Product AS p
                   WHERE p.id = :id
                   """)
    Optional<ProductResponseDTO> getResponseById(@Param("id") UUID id);


}