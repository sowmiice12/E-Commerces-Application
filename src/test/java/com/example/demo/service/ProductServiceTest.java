package com.example.demo.service;


import com.example.demo.Security.JwtUtil;
import com.example.demo.dto.CustomerDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.entity.CustomerEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {


    @Mock
    private ProductRepository repo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private ProductService productService;

    private ProductDto productDto;
    private ProductEntity productEntity;

    @BeforeEach
    void setUp() {
        productDto = new ProductDto();
        productDto.setProductName("washing machine");
        productDto.setProductCode("wm0001");
        productDto.setProductQuantity(45);
        productDto.setProductPrice(45000);

        productEntity = new ProductEntity();
        productEntity.setProductName("washing machine");
        productEntity.setProductCode("wm0001");
        productEntity.setProductQuantity(45);
        productEntity.setProductPrice(45000);

    }
    @Test
    void testSaveProduct(){
        doNothing().when(repo).upsertProduct(
                anyString(),
                anyString(),
                anyDouble(),
                anyInt()
        );
        ProductDto savedDto = productService.saveProduct(productDto);
        // Assert
        assertNotNull(savedDto);
        // Verify repository method was called
        verify(repo, times(1)).upsertProduct(
                anyString(), anyString(), anyDouble(),
                anyInt());
    }
    @Test
    void testGetAllProducts() {
        // Arrange
        when(repo.getAllProducts()).thenReturn(Arrays.asList(productEntity));
        // Act
        List<ProductDto> products = productService.getAllProducts();
        // Assert
        assertEquals(1, products.size());
        assertEquals("washing machine", products.get(0).getProductName());
        assertEquals("wm0001", products.get(0).getProductCode());
        assertEquals(45000, products.get(0).getProductPrice());
        assertEquals(45, products.get(0).getProductQuantity());
    }
    @Test
    void testGetProductById() {

        // Arrange
        when(repo.findProductById(1L)).thenReturn(productEntity);

        // Act
        ProductDto dto = productService.getProductById(1L);

        // Assert
        assertNotNull(dto);
        assertEquals("washing machine", dto.getProductName());
    }

    @Test
    void testUpdateProductSuccess() {
        // Arrange
        when(repo.updateProduct(
                1L,
                "wm0001",
                "washing machine",
                45000.0,
                45
        )).thenReturn(1);
        // Act
        String result = productService.updateProduct(1L, productDto);
        // Assert
        assertEquals("Updated Successfully", result);
    }
    @Test
    void testDeleteProductSuccess() {

        // Arrange
        when(repo.deleteProductById(1L)).thenReturn(1);

        // Act
        String result = productService.deleteProduct(1L);

        // Assert
        assertEquals("Deleted Successfully", result);
    }

    @Test
    void testDeleteProductNotFound() {

        // Arrange
        when(repo.deleteProductById(99L)).thenReturn(0);

        // Act
        String result = productService.deleteProduct(99L);

        // Assert
        assertEquals("Product Not Found", result);
    }
}
