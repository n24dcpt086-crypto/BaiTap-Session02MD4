package com.example.baitap3.InventoryService.controller;

import com.example.baitap3.InventoryService.dto.InventoryResDTO;
import com.example.baitap3.InventoryService.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/inventory")
@RequiredArgsConstructor
public class InventoryController {
    private final InventoryService inventoryService;

    @GetMapping
    public ResponseEntity<List<InventoryResDTO>> getAllProducts() {

        return ResponseEntity.ok(
                inventoryService.getAllProducts()
        );
    }

    @GetMapping("/health-check")
    public ResponseEntity<String> healthCheck() {

        return ResponseEntity.ok("Inventory Service is Up");
    }
}
