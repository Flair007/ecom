package com.example.ecommerce.dto;

import jakarta.validation.constraints.*;

import lombok.Data;

@Data
public class ProductRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String description;

    @Positive
    private double price;

    @PositiveOrZero
    private int stock;
}