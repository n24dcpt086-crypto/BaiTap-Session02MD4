package com.example.baitap3_update.Inventory_Service.service;

import com.example.baitap3_update.Inventory_Service.dto.ProductReqDTO;
import com.example.baitap3_update.Inventory_Service.dto.ProductResDTO;
import com.example.baitap3_update.Inventory_Service.entity.Product;
import com.example.baitap3_update.Inventory_Service.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private ProductResDTO toDTO(Product product) {

        return ProductResDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .build();
    }
    public List<ProductResDTO> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }
    public ProductResDTO getProductById(Long id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Không tìm thấy sản phẩm ID: " + id
                ));

        return toDTO(product);
    }
    public ProductResDTO createProduct(
            ProductReqDTO request
    ) {

        Product product = Product.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .build();

        Product savedProduct = productRepository.save(product);

        return toDTO(savedProduct);
    }
    public List<ProductResDTO> searchProducts(String name) {

        return productRepository
                .findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::toDTO)
                .toList();
    }
    public void deleteProduct(Long id) {

        if (!productRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Không tìm thấy sản phẩm ID: " + id
            );
        }
        productRepository.deleteById(id);
    }
}
