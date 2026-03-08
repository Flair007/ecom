package com.example.ecommerce.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItem {

    private String productId;

    private int quantity;
}