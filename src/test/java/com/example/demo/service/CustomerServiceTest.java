package com.example.demo.service;

import com.example.demo.Security.JwtUtil;
import com.example.demo.dto.CustomerDto;
import com.example.demo.entity.CustomerEntity;
import com.example.demo.repository.CustomerRepository;
//test
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository repository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private CustomerService customerService;

    private CustomerDto customerDto;
    private CustomerEntity customerEntity;

    @BeforeEach
    void setUp() {
        customerDto = new CustomerDto();
        customerDto.setName("John");
        customerDto.setMobile("1234567890");
        customerDto.setPassword("password");
        customerDto.setAddress("123 Street");
        customerDto.setRole("USER");

        customerEntity = new CustomerEntity();
        customerEntity.setName("John");
        customerEntity.setMobile("1234567890");
        customerEntity.setPassword("encodedPassword");
        customerEntity.setAddress("123 Street");
        customerEntity.setRole("USER");
    }
    @Test
    void testSaveCustomer() {

        // Arrange
        // Mock password encoding
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
        // Mock repository for void method
        doNothing().when(repository).upsertCustomer(
                anyString(), anyString(), anyString(), anyString(), anyString()
        );
        // Act
        CustomerDto savedDto = customerService.saveCustomer(customerDto);
        // Assert
        assertNotNull(savedDto);
        assertEquals("encodedPassword", savedDto.getPassword());
        // Verify repository method was called
        verify(repository, times(1)).upsertCustomer(
                anyString(), anyString(), anyString(), anyString(), anyString());
    }

    @Test
    void testLoginSuccess() {
        when(repository.findByMobile("1234567890")).thenReturn(customerEntity);
        when(passwordEncoder.matches("password", "encodedPassword")).thenReturn(true);
        when(jwtUtil.generateToken("1234567890", "USER")).thenReturn("mockToken");
        String token = customerService.login("1234567890", "password");
        assertEquals("mockToken", token);
    }
    @Test
    void testLoginFailureInvalidPassword() {
        //arrange
        when(repository.findByMobile("1234567890")).thenReturn(customerEntity);
        when(passwordEncoder.matches("wrong", "encodedPassword")).thenReturn(false);
        //act
        String result = customerService.login("1234567890", "wrong");
        // Assert
        assertEquals("Invalid password", result);
    }

    @Test
    void testGetAllCustomers() {
        //arrange
        when(repository.getAllCustomers()).thenReturn(Arrays.asList(customerEntity));
        when(passwordEncoder.matches("password", "encodedPassword")).thenReturn(true); // MOCK this

        //act
        List<CustomerDto> customers = customerService.getAllCustomers();
        //assert
        assertEquals(1, customers.size());
        assertEquals("John", customers.get(0).getName());
        assertEquals("1234567890",customers.get(0).getMobile());
        String rawPassword = "password"; // original password
        String encodedPassword = customers.get(0).getPassword(); // encoded password from DTO
        assertTrue(passwordEncoder.matches(rawPassword, encodedPassword));
        assertEquals("123 Street",customers.get(0).getAddress());
        assertEquals("USER",customers.get(0).getRole());
    }
    @Test
    void testGetCustomerById() {
        when(repository.findCustomerById(1L)).thenReturn(customerEntity);

        CustomerDto dto = customerService.getCustomerById(1L);

        assertNotNull(dto);
        assertEquals("John", dto.getName());
    }

    @Test
    void testUpdateCustomer() {
        customerDto.setPassword("newPassword");
        when(passwordEncoder.encode("newPassword")).thenReturn("encodedNewPassword");
        when(repository.updateCustomer(1L, "John", "1234567890", "encodedNewPassword", "123 Street", "USER"))
                .thenReturn(1);

        String result = customerService.updateCustomer(1L, customerDto);

        assertEquals("Customer updated successfully", result);
    }

    @Test
    void testDeleteCustomer() {
        when(repository.deleteCustomerById(1L)).thenReturn(1);

        String result = customerService.deleteCustomer(1L);

        assertEquals("Customer deleted successfully", result);
    }
}
