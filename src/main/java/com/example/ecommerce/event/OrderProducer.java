package com.example.ecommerce.event;

import com.example.ecommerce.model.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderProducer {

    private final KafkaTemplate<String,OrderEvent> kafkaTemplate;

    public void sendOrderEvent(Order order){

        OrderEvent event =
                new OrderEvent(order.getId(),order.getUserId());

        kafkaTemplate.send("order-topic",event);
    }
}