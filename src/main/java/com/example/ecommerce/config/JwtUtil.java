package com.example.ecommerce.config;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    private final String SECRET = "secretkey";

    public String generateToken(String username) {

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+86400000))
                .signWith(SignatureAlgorithm.HS256, SECRET)
                .compact();
    }

    public String extractUsername(String token) {
       byte bytes[]=SECRET.getBytes(StandardCharsets.UTF_8);

        return Jwts.parser()
                .verifyWith(Keys.hmacShaKeyFor(bytes))
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}