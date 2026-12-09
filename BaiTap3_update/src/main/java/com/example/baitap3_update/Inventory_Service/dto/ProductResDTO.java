package com.example.baitap3_update.Inventory_Service.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductResDTO {
    private Long id;

    private String name;

    private String description;

    private BigDecimal price;

    private Integer quantity;
}
