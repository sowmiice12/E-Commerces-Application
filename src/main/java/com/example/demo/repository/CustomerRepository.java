package com.example.demo.repository;

import com.example.demo.entity.CustomerEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {

    // "upsert" (insert அல்லது update) செய்முறை
    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO customers (name, mobile, password, address, role)
        VALUES (:name, :mobile, :password, :address, :role)
        ON DUPLICATE KEY UPDATE name = :name, password = :password, address = :address, role = :role
        """, nativeQuery = true)
    void upsertCustomer(
            @Param("name") String name,
            @Param("mobile") String mobile,
            @Param("password") String password,
            @Param("address") String address,
            @Param("role") String role
    );

    // அனைத்து வாடிக்கையாளர்களையும் பெறும்
    @Query(value = "SELECT * FROM customers", nativeQuery = true)
    List<CustomerEntity> getAllCustomers();

//    @Query(value = "SELECT * FROM customers WHERE mobile = :mobile", nativeQuery = true)
//    CustomerEntity findByMobile(@Param("mobile") String mobile);

    @Query(value = "SELECT * FROM customers WHERE mobile = :mobile", nativeQuery = true)
    CustomerEntity findByMobile(@Param("mobile") String mobile);

    // வாடிக்கையாளரை ID மூலம் பெறும்
    @Query(value = "SELECT * FROM customers WHERE id = :id", nativeQuery = true)
    CustomerEntity findCustomerById(@Param("id") Long id);

    // வாடிக்கையாளரை ID மூலம் புதுப்பிக்கும்
    @Modifying
    @Transactional
    @Query(value = """
        UPDATE customers
        SET name = :name, mobile = :mobile, password = :password, address = :address, role = :role
        WHERE id = :id
        """, nativeQuery = true)
    int updateCustomer(
            @Param("id") Long id,
            @Param("name") String name,
            @Param("mobile") String mobile,
            @Param("password") String password,
            @Param("address") String address,
            @Param("role") String role
    );

    // வாடிக்கையாளரை ID மூலம் அழிக்கும்
    @Modifying
    @Transactional
    @Query(value = "DELETE FROM customers WHERE id = :id", nativeQuery = true)
    int deleteCustomerById(@Param("id") Long id);
}
