package com.example.ecommerce.service;

import com.example.ecommerce.model.Cart;
import com.example.ecommerce.model.CartItem;
import com.example.ecommerce.repository.CartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.ArrayList;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;

    public Mono<Cart> addItem(String userId, CartItem item){

        return cartRepository.findByUserId(userId)
                .defaultIfEmpty(
                        Cart.builder()
                                .userId(userId)
                                .items(new ArrayList<>())
                                .build()
                )
                .flatMap(cart -> {

                    cart.getItems().add(item);

                    return cartRepository.save(cart);
                });
    }

}