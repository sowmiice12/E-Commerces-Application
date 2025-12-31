package com.example.demo.controller;

import com.example.demo.dto.CartDTO;
import com.example.demo.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/add")
    public CartDTO addToCart(@RequestBody CartDTO cartDTO) {
        return cartService.addToCart(
                cartDTO.getCustomerId(),
                cartDTO.getProductId(),
                cartDTO.getQuantity()
        );
    }
    @DeleteMapping("/remove/{customerId}/{productId}")
    public void removeFromCart(@PathVariable Long customerId,
                               @PathVariable Long productId) {
        cartService.removeFromCart(customerId, productId);
    }




}
