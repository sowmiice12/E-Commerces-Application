package com.example.demo.mapper;

import com.example.demo.dto.CustomerDto;
import com.example.demo.entity.CustomerEntity;

public class CustomerMapper {

    // Convert Entity to DTO
    public static CustomerDto toDto(CustomerEntity entity) {
        CustomerDto dto = new CustomerDto();
        dto.setId(entity.getId());
        dto.setName(entity.getName());
        dto.setMobile(entity.getMobile());
        dto.setPassword(entity.getPassword());
        dto.setAddress(entity.getAddress());
        dto.setRole(entity.getRole());
        return dto;
    }

    // Convert DTO to Entity
    public static CustomerEntity toEntity(CustomerDto dto) {
        CustomerEntity entity = new CustomerEntity();
        entity.setId(dto.getId());
        entity.setName(dto.getName());
        entity.setMobile(dto.getMobile());
        entity.setPassword(dto.getPassword());
        entity.setAddress(dto.getAddress());
        entity.setRole(dto.getRole());
        return entity;
    }
}
