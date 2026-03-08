package com.example.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.ReactiveRedisConnectionFactory;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.serializer.RedisSerializationContext;

import static org.springframework.data.redis.core.ReactiveRedisTemplate.*;

@Configuration
public class RedisConfig {

    @Bean
    ReactiveRedisTemplate<String,String> redisTemplate(
            ReactiveRedisConnectionFactory factory) {

        return new ReactiveRedisTemplate<>(factory,
                RedisSerializationContext.string());
    }
}