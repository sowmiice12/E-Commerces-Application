package com.example.demo.mapper;

import com.example.demo.dto.ProductDto;
import com.example.demo.entity.ProductEntity;

public class ProductMapper {

    public static ProductDto toDto(ProductEntity entity) {
        ProductDto dto = new ProductDto();
        dto.setProductId(entity.getProductId());
        dto.setProductCode(entity.getProductCode());
        dto.setProductName(entity.getProductName());
        dto.setProductPrice(entity.getProductPrice());
        dto.setProductQuantity(entity.getProductQuantity());
        return dto;
    }

    public static ProductEntity toEntity(ProductDto dto) {
        ProductEntity entity = new ProductEntity();
        entity.setProductId(dto.getProductId());
        entity.setProductCode(dto.getProductCode());
        entity.setProductName(dto.getProductName());
        entity.setProductPrice(dto.getProductPrice());
        entity.setProductQuantity(dto.getProductQuantity());
        return entity;
    }
}
