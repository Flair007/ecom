package com.example.ecommerce.service;

import com.example.ecommerce.event.OrderProducer;
import com.example.ecommerce.model.Order;
import com.example.ecommerce.repository.CartRepository;
import com.example.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final CartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final OrderProducer producer;

    public Mono<Order> checkout(String userId){

        return cartRepository.findByUserId(userId)
                .flatMap(cart -> {

                    double total = cart.getItems()
                            .stream()
                            .mapToDouble(i -> i.getQuantity()*100)
                            .sum();

                    Order order = Order.builder()
                            .userId(userId)
                            .items(cart.getItems())
                            .totalAmount(total)
                            .build();

                    return orderRepository.save(order);
                })
                .doOnNext(producer::sendOrderEvent);
    }
}