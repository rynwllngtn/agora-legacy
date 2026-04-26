package dev.rynwllngtn.agoramarket.domain.seller.service;

import dev.rynwllngtn.agoramarket.domain.seller.Seller;
import dev.rynwllngtn.agoramarket.domain.seller.SellerMapper;
import dev.rynwllngtn.agoramarket.domain.seller.SellerRepository;
import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerCreateRequestDTO;
import dev.rynwllngtn.agoramarket.domain.seller.dto.SellerResponseDTO;
import dev.rynwllngtn.agoramarket.infrastructure.exceptions.database.DatabaseException.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class SellerServiceImplementation implements SellerService {

    private final SellerRepository sellerRepository;
    private final SellerMapper sellerMapper;

    @Override
    public Seller findById(UUID id) {
        Optional<Seller> seller = sellerRepository.findById(id);
        return seller.orElseThrow(
                () -> new ResourceNotFoundException(Seller.class, id));
    }

    @Override
    public SellerResponseDTO getResponseById(UUID id) {
        Optional<SellerResponseDTO> responseDTO = sellerRepository.getResponseById(id);
        return responseDTO.orElseThrow(
                () -> new ResourceNotFoundException(Seller.class, id));
    }

    @Override
    public SellerResponseDTO insert(SellerCreateRequestDTO createRequestDTO) {
        Seller seller = sellerMapper.toEntity(createRequestDTO);
        seller = sellerRepository.save(seller);
        return sellerMapper.toResponseDTO(seller);
    }

    @Override
    public SellerResponseDTO deactivate(UUID id) {
        Seller seller = findById(id);
        seller.deactivate();
        seller = sellerRepository.save(seller);
        return sellerMapper.toResponseDTO(seller);
    }

    @Override
    public SellerResponseDTO reactivate(UUID id) {
        Seller seller = findById(id);
        seller.reactivate();
        seller = sellerRepository.save(seller);
        return sellerMapper.toResponseDTO(seller);
    }

}