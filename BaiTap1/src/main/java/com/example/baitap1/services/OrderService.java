
package com.example.baitap1.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    public String healthCheck() {
        return "Order Service is Up";
    }
}
