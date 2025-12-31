package com.example.demo.repository;
import com.example.demo.entity.ProductEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {
    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO products (product_code, product_name, product_price, product_quantity)
        VALUES (:code, :name, :price, :qty)
        ON DUPLICATE KEY UPDATE product_quantity = product_quantity + VALUES(product_quantity)
        """, nativeQuery = true)
    void upsertProduct(
            @Param("code") String code,
            @Param("name") String name,
            @Param("price") double price,
            @Param("qty") int qty
    );

    @Query(value = "SELECT * FROM products", nativeQuery = true)
    List<ProductEntity> getAllProducts();

    @Query(value = "SELECT * FROM products WHERE product_id = :id", nativeQuery = true)
    ProductEntity findProductById(@Param("id") Long id);
    @Modifying
    @Transactional
    @Query(value = """
        UPDATE products
        SET product_code = :code, product_name = :name, product_price = :price, product_quantity = :qty
        WHERE product_id = :id
        """, nativeQuery = true)
    int updateProduct(
            @Param("id") Long id,
            @Param("code") String code,
            @Param("name") String name,
            @Param("price") double price,
            @Param("qty") int qty
    );

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM products WHERE product_id = :id", nativeQuery = true)
    int deleteProductById(@Param("id") Long id);

    // ✅ Reduce product quantity
    @Modifying
    @Transactional
    @Query(value = """
        UPDATE products
        SET product_quantity = product_quantity - :qty
        WHERE product_id = :productId AND product_quantity >= :qty
        """, nativeQuery = true)
    int reduceStock(
            @Param("productId") Long productId,
            @Param("qty") int qty
    );

    // ✅ Restore quantity when remove from cart
    @Modifying
    @Transactional
    @Query(value = """
        UPDATE products
        SET product_quantity = product_quantity + :qty
        WHERE product_id = :productId
        """, nativeQuery = true)
    int restoreStock(
            @Param("productId") Long productId,
            @Param("qty") int qty
    );

    // ✅ Get product price
    @Query(value = """
        SELECT product_price 
        FROM products 
        WHERE product_id = :productId
        """, nativeQuery = true)
    double getProductPrice(@Param("productId") Long productId);











}
