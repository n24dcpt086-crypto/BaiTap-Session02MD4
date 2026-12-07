package com.example.baitap3.InventoryService.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InventoryResDTO {
    private Long id;
    private String name;
    private String sku;
    private Integer stockQuantity;
}

