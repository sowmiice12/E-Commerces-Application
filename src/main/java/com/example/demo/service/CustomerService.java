package com.example.demo.service;

import com.example.demo.Security.JwtUtil;
import com.example.demo.dto.CustomerDto;
import com.example.demo.entity.CustomerEntity;
import com.example.demo.mapper.CustomerMapper;
import com.example.demo.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {


    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CustomerRepository repository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    // Save or Update (Upsert)
//    public CustomerDto saveCustomer(CustomerDto dto) {
//        repository.upsertCustomer(dto.getName(), dto.getMobile(), dto.getPassword(), dto.getAddress(), dto.getRole());
//        return dto;
//    }
    public CustomerDto saveCustomer(CustomerDto dto) {
        // Encrypt the password before saving
        String encodedPassword = passwordEncoder.encode(dto.getPassword());
        dto.setPassword(encodedPassword);

        repository.upsertCustomer(dto.getName(), dto.getMobile(), encodedPassword, dto.getAddress(), dto.getRole());
        return dto;
    }



//    public String login(String mobile, String rawPassword) {
//        CustomerEntity entity = repository.findByMobile(mobile);
//        if (entity == null) {
//            return "User not found";
//        }
//
//        // hashed password verify
//        if (passwordEncoder.matches(rawPassword, entity.getPassword())) {
//            return "Login successful";
//        } else {
//            return "Invalid password";
//        }
//    }

    public String login(String mobile, String rawPassword) {
        CustomerEntity entity = repository.findByMobile(mobile);
        if (entity == null) {
            return "User not found";
        }

        if (passwordEncoder.matches(rawPassword, entity.getPassword())) {
            // JWT generate
            return jwtUtil.generateToken(entity.getMobile(), entity.getRole());
        } else {
            return "Invalid password";
        }
    }




    // Get all customers
    public List<CustomerDto> getAllCustomers() {
        return repository.getAllCustomers()
                .stream()
                .map(CustomerMapper::toDto)
                .collect(Collectors.toList());
    }

    // Get customer by ID
    public CustomerDto getCustomerById(Long id) {
        CustomerEntity entity = repository.findCustomerById(id);
        return entity == null ? null : CustomerMapper.toDto(entity);
    }

    // Update customer
//    public String updateCustomer(Long id, CustomerDto dto) {
//        int updated = repository.updateCustomer(id, dto.getName(), dto.getMobile(), dto.getPassword(), dto.getAddress(), dto.getRole());
//        return updated > 0 ? "Customer updated successfully" : "Customer not found";
//    }

//    public String updateCustomer(Long id, CustomerDto dto) {
//        // Encrypt the password before updating
//        String encodedPassword = passwordEncoder.encode(dto.getPassword());
//        dto.setPassword(encodedPassword);
//
//        int updated = repository.updateCustomer(id, dto.getName(), dto.getMobile(), encodedPassword, dto.getAddress(), dto.getRole());
//        return updated > 0 ? "Customer updated successfully" : "Customer not found";
//    }
public String updateCustomer(Long id, CustomerDto dto) {
    // password இருந்தால் hash செய்யும்
    if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
        dto.setPassword(passwordEncoder.encode(dto.getPassword()));
    }

    int updated = repository.updateCustomer(
            id,
            dto.getName(),
            dto.getMobile(),
            dto.getPassword(),
            dto.getAddress(),
            dto.getRole()
    );
    return updated > 0 ? "Customer updated successfully" : "Customer not found";
}

    // Delete customer
    public String deleteCustomer(Long id) {
        int deleted = repository.deleteCustomerById(id);
        return deleted > 0 ? "Customer deleted successfully" : "Customer not found";
    }
}
