package com.example.demo.repository;

import com.example.demo.entity.CartEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CartRepository extends JpaRepository<CartEntity, Long> {

    // ✅ Check item already in cart
    @Query(value = """
        SELECT * FROM cart 
        WHERE customer_id = :custId AND product_id = :prodId
        """, nativeQuery = true)
    CartEntity findCartItem(
            @Param("custId") Long custId,
            @Param("prodId") Long prodId
    );

    // ✅ Insert new cart item
    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO cart (customer_id, product_id, quantity, price)
        VALUES (:custId, :prodId, :qty, :price)
        """, nativeQuery = true)
    void addCartItem(
            @Param("custId") Long custId,
            @Param("prodId") Long prodId,
            @Param("qty") int qty,
            @Param("price") double price
    );

    // ✅ Update quantity
    @Modifying
    @Transactional
    @Query(value = """
        UPDATE cart 
        SET quantity = quantity + :qty 
        WHERE customer_id = :custId AND product_id = :prodId
        """, nativeQuery = true)
    int updateCartQty(
            @Param("custId") Long custId,
            @Param("prodId") Long prodId,
            @Param("qty") int qty
    );

    // ✅ Remove item from cart
    @Modifying
    @Transactional
    @Query(value = """
        DELETE FROM cart 
        WHERE customer_id = :custId AND product_id = :prodId
        """, nativeQuery = true)
    int removeCartItem(
            @Param("custId") Long custId,
            @Param("prodId") Long prodId
    );

    // ✅ View cart
    @Query(value = "SELECT * FROM cart WHERE customer_id = :custId", nativeQuery = true)
    List<CartEntity> getCartByCustomer(@Param("custId") Long custId);
    // ✅ Reduce stock
    @Modifying
    @Transactional
    @Query(value = """
    UPDATE products 
    SET product_quantity = product_quantity - :qty
    WHERE product_id = :prodId AND product_quantity >= :qty
    """, nativeQuery = true)
    int reduceStock(@Param("prodId") Long prodId, @Param("qty") int qty);

    // ✅ Restore stock (when remove from cart)
    @Modifying
    @Transactional
    @Query(value = """
    UPDATE products 
    SET product_quantity = product_quantity + :qty
    WHERE product_id = :prodId
    """, nativeQuery = true)
    int restoreStock(@Param("prodId") Long prodId, @Param("qty") int qty);

    // ✅ Get product price
    @Query(value = "SELECT product_price FROM products WHERE product_id = :id", nativeQuery = true)
    double getProductPrice(@Param("id") Long id);



}
