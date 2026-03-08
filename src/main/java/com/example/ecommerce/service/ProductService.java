package com.example.ecommerce.service;

import com.example.ecommerce.dto.ProductRequest;
import com.example.ecommerce.dto.ProductResponse;
import com.example.ecommerce.mapper.ProductMapper;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repo;
    private final ProductMapper mapper;

    public Mono<ProductResponse> create(ProductRequest req){

        Product product = mapper.toEntity(req);

        return repo.save(product)
                .map(mapper::toResponse);
    }

    public Flux<ProductResponse> getAll(){

        return repo.findAll()
                .map(mapper::toResponse);
    }
}