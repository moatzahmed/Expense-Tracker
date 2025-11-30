package com.efinance.expenseTracker.security.service;


import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.sql.Date;
import java.time.Instant;
import java.util.Map;

@Service
public class JwtService {
    private final SecretKey secretKey;
    private final long expiration;

    public JwtService(Environment environment) {
        this.secretKey = Keys.hmacShaKeyFor(Decoders.BASE64.decode(environment.getProperty("security.jwt.secret")));
        this.expiration = environment.getProperty("security.jwt.exp-minutes", Long.class);
    }

    public String generateToken(String sub, Map<String, Object> claims) {
        Instant now = Instant.now();
        Instant expiry = now.plusSeconds(expiration * 60);
        return Jwts.builder()
                .setSubject(sub)
                .addClaims(claims)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(expiry))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();

    }

    public Jws<Claims> parseToken(String token) {


        try {
            var parsedJwt = Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            return parsedJwt;
        } catch (Exception e) {
            System.out.println("Error while parsing token: " + e.getClass().getSimpleName() + " - " + e.getMessage());
            throw e; // or return null / your own exception
        }

    }
}