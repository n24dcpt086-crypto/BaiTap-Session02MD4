package com.example.baitap3_update.Inventory_Service.controller;

import com.example.baitap3_update.Inventory_Service.dto.ProductReqDTO;
import com.example.baitap3_update.Inventory_Service.dto.ProductResDTO;
import com.example.baitap3_update.Inventory_Service.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    @GetMapping
    public List<ProductResDTO> getAllProducts() {
        return productService.getAllProducts();
    }
    @GetMapping("/{id}")
    public ProductResDTO getProductById(
            @PathVariable Long id) {

        return productService.getProductById(id);
    }
    @PostMapping
    public ProductResDTO createProduct(
            @Valid @RequestBody ProductReqDTO request) {

        return productService.createProduct(request);
    }
    @GetMapping("/search")
    public List<ProductResDTO> searchProducts(
            @RequestParam String name) {

        return productService.searchProducts(name);
    }
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {

        productService.deleteProduct(id);

        return "Xóa sản phẩm thành công!";
    }
}
