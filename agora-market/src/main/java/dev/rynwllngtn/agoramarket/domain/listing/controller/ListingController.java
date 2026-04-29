package dev.rynwllngtn.agoramarket.domain.listing.controller;

import dev.rynwllngtn.agoramarket.domain.listing.dto.ListingCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.listing.dto.ListingResponseDTO;
import dev.rynwllngtn.agoramarket.domain.listing.service.ListingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

@RequiredArgsConstructor
@RestController
public class ListingController implements ListingControllerAPI {

    private final ListingService listingService;

    @Override
    public ResponseEntity<ListingResponseDTO> findById(UUID id) {
        ListingResponseDTO responseDTO = listingService.getResponseById(id);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Override
    public ResponseEntity<ListingResponseDTO> insert(ListingCreateRequestDTO createRequestDTO) {
        ListingResponseDTO responseDTO = listingService.insert(createRequestDTO);
        URI uri = ServletUriComponentsBuilder.
                  fromCurrentRequest().
                  path("/{id}").
                  buildAndExpand(responseDTO.id()).
                  toUri();

        return ResponseEntity.created(uri).body(responseDTO);
    }

    @Override
    public ResponseEntity<ListingResponseDTO> open(UUID id) {
        ListingResponseDTO responseDTO = listingService.open(id);
        return ResponseEntity.ok().body(responseDTO);
    }

    @Override
    public ResponseEntity<ListingResponseDTO> close(UUID id) {
        ListingResponseDTO responseDTO = listingService.close(id);
        return ResponseEntity.ok().body(responseDTO);
    }

}