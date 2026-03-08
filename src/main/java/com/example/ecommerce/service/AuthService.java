package com.example.ecommerce.service;

import com.example.ecommerce.config.JwtUtil;
import com.example.ecommerce.dto.LoginRequest;
import com.example.ecommerce.dto.RegisterRequest;
import com.example.ecommerce.model.User;
import com.example.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    public Mono<String> register(RegisterRequest req){

        User user = User.builder()
                .username(req.getUsername())
                .password(req.getPassword())
                .role("USER")
                .build();

        return userRepository.save(user)
                .map(u -> jwtUtil.generateToken(u.getUsername()));
    }

    public Mono<String> login(LoginRequest req){

        return userRepository.findByUsername(req.getUsername())
                .filter(u -> u.getPassword().equals(req.getPassword()))
                .map(u -> jwtUtil.generateToken(u.getUsername()));
    }
}