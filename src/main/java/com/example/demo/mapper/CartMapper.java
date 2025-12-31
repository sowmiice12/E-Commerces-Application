package com.example.demo.mapper;

import com.example.demo.dto.CartDTO;
import com.example.demo.entity.CartEntity;

public class CartMapper {

    // Entity → DTO
    public static CartDTO toDTO(CartEntity entity) {
        if (entity == null) {
            return null;
        }

        CartDTO dto = new CartDTO();
        dto.setCartId(entity.getCartId());
        dto.setCustomerId(entity.getCustomerId());
        dto.setProductId(entity.getProductId());
        dto.setQuantity(entity.getQuantity());
        dto.setPrice(entity.getPrice());

        return dto;
    }

    // DTO → Entity
    public static CartEntity toEntity(CartDTO dto) {
        if (dto == null) {
            return null;
        }

        CartEntity entity = new CartEntity();
        entity.setCartId(dto.getCartId());
        entity.setCustomerId(dto.getCustomerId());
        entity.setProductId(dto.getProductId());
        entity.setQuantity(dto.getQuantity());
        entity.setPrice(dto.getPrice());

        return entity;
    }
}
