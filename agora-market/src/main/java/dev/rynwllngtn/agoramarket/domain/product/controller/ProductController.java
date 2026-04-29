package dev.rynwllngtn.agoramarket.domain.product.controller;

import dev.rynwllngtn.agoramarket.domain.product.dto.ProductCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.product.dto.ProductResponseDTO;
import dev.rynwllngtn.agoramarket.domain.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class ProductController implements ProductControllerAPI {

    private final ProductService productService;

    @Override
    public ResponseEntity<ProductResponseDTO> findById(UUID id) {
        ProductResponseDTO responseDTO = productService.getResponseById(id);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Override
    public ResponseEntity<ProductResponseDTO> insert(ProductCreateRequestDTO createRequestDTO) {
        ProductResponseDTO responseDTO = productService.insert(createRequestDTO);
        URI uri = ServletUriComponentsBuilder.
                  fromCurrentRequest().
                  path("/{id}").
                  buildAndExpand(responseDTO.id()).
                  toUri();

        return ResponseEntity.created(uri).body(responseDTO);
    }

}