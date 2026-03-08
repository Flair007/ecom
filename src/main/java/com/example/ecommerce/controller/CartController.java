package com.example.ecommerce.controller;

import com.example.ecommerce.dto.CartRequest;
import com.example.ecommerce.model.Cart;
import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/{userId}")
    public Mono<Cart> addItem(
            @PathVariable String userId,
            @RequestBody CartRequest req){

        CartItem item =
                new CartItem(req.getProductId(),req.getQuantity());

        return cartService.addItem(userId,item);
    }
}