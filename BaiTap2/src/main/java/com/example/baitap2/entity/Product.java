package com.example.baitap2.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String sku;

    @Column(name = "import_price", nullable = false,
            precision = 15, scale = 2)
    private BigDecimal importPrice;

    @Column(name = "sell_price", nullable = false,
            precision = 15, scale = 2)
    private BigDecimal sellPrice;

    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;
}
