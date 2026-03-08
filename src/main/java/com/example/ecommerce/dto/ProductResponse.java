package com.example.ecommerce.dto;

import lombok.*;

@Data
@Builder
public class ProductResponse {

    private String id;

    private String name;

    private String description;

    private double price;
}