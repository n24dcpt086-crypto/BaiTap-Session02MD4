package com.example.baitap1.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderReqDTO {
    private String orderCode;
    private Double totalPrice;
}
