package com.example.demo.service;

import com.example.demo.dto.CartDTO;
import com.example.demo.entity.CartEntity;
import com.example.demo.mapper.CartMapper;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepo;

    @Autowired
    private ProductRepository productRepo;

    @Transactional
    public CartDTO addToCart(Long customerId, Long productId, int qty) {
        int stockUpdated = productRepo.reduceStock(productId, qty);
        if (stockUpdated == 0) {
            throw new RuntimeException("Out of stock");
        }

        CartEntity cart = cartRepo.findCartItem(customerId, productId);

        if (cart != null) {
            cartRepo.updateCartQty(customerId, productId, qty);
            cart.setQuantity(cart.getQuantity() + qty);
        } else {
            double price = productRepo.getProductPrice(productId);
            cartRepo.addCartItem(customerId, productId, qty, price);
            cart = cartRepo.findCartItem(customerId, productId);
        }

        return CartMapper.toDTO(cart);
    }
    @Transactional
    public void removeFromCart(Long customerId, Long productId) {
        CartEntity cart = cartRepo.findCartItem(customerId, productId);
        if (cart != null) {
            // Restore stock
            productRepo.restoreStock(productId, cart.getQuantity());
            // Remove from cart
            cartRepo.removeCartItem(customerId, productId);
        }
    }



}
