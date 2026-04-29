package dev.rynwllngtn.agoramarket.domain.seller.controller;

import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerResponseDTO;
import dev.rynwllngtn.agoramarket.domain.seller.service.SellerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class SellerController implements SellerControllerAPI {

    private final SellerService sellerService;

    @Override
    public ResponseEntity<SellerResponseDTO> findById(UUID id) {
        SellerResponseDTO responseDTO = sellerService.getResponseById(id);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Override
    public ResponseEntity<SellerResponseDTO> insert(SellerCreateRequestDTO createRequestDTO) {
        SellerResponseDTO responseDTO = sellerService.insert(createRequestDTO);
        URI uri = ServletUriComponentsBuilder.
                  fromCurrentRequest().
                  path("/{id}").
                  buildAndExpand(responseDTO.id()).
                  toUri();

        return ResponseEntity.created(uri).body(responseDTO);
    }

    @Override
    public ResponseEntity<SellerResponseDTO> deactivate(UUID id) {
        SellerResponseDTO responseDTO = sellerService.deactivate(id);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Override
    public ResponseEntity<SellerResponseDTO> reactivate(UUID id) {
        SellerResponseDTO responseDTO = sellerService.reactivate(id);
        return ResponseEntity.ok().body(responseDTO);
    }

}