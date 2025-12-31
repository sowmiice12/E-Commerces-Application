package com.example.demo.service;

import com.example.demo.dto.ProductDto;
import com.example.demo.entity.ProductEntity;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    // Save / Upsert
    public ProductDto saveProduct(ProductDto dto) {
        repo.upsertProduct(dto.getProductCode(), dto.getProductName(), dto.getProductPrice(), dto.getProductQuantity());
        return dto;
    }

    // Get all
    public List<ProductDto> getAllProducts() {
        return repo.getAllProducts()
                .stream()
                .map(e -> {
                    ProductDto dto = new ProductDto();
                    dto.setProductId(e.getProductId());
                    dto.setProductCode(e.getProductCode());
                    dto.setProductName(e.getProductName());
                    dto.setProductPrice(e.getProductPrice());
                    dto.setProductQuantity(e.getProductQuantity());
                    return dto;
                }).collect(Collectors.toList());
    }

    // Get by ID
    public ProductDto getProductById(Long id) {
        ProductEntity e = repo.findProductById(id);
        if (e == null) return null;
        ProductDto dto = new ProductDto();
        dto.setProductId(e.getProductId());
        dto.setProductCode(e.getProductCode());
        dto.setProductName(e.getProductName());
        dto.setProductPrice(e.getProductPrice());
        dto.setProductQuantity(e.getProductQuantity());
        return dto;
    }

    // Update
    public String updateProduct(Long id, ProductDto dto) {
        int updated = repo.updateProduct(id, dto.getProductCode(), dto.getProductName(), dto.getProductPrice(), dto.getProductQuantity());
        return updated > 0 ? "Updated Successfully" : "Product Not Found";
    }

    // Delete
    public String deleteProduct(Long id) {
        int deleted = repo.deleteProductById(id);
        return deleted > 0 ? "Deleted Successfully" : "Product Not Found";
    }
}
