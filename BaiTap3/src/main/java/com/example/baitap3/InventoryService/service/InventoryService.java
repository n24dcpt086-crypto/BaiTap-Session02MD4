package com.example.baitap3.InventoryService.service;

import com.example.baitap3.InventoryService.dto.InventoryResDTO;
import com.example.baitap3.InventoryService.repositories.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {
    private final InventoryRepository inventoryRepository;

    public List<InventoryResDTO> getAllProducts() {

        return inventoryRepository.findAll()
                .stream()
                .map(product -> InventoryResDTO.builder()
                        .id(product.getId())
                        .name(product.getName())
                        .sku(product.getSku())
                        .stockQuantity(product.getStockQuantity())
                        .build())
                .toList();
    }
}
