package com.asish.store_app.service;

import com.asish.store_app.entity.User;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SecurityException;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey secretKey;
    private final long expiration;

    public JwtService(
            @Value("${jwt.secret}") String secret,
            @Value("${jwt.expiration}") long expiration
    ) {
        // Convert the secret string into a secure HMAC key
        this.secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expiration = expiration;
    }


    public String generateToken(User user) {
        Instant now = Instant.now();
        Date issuedAt = Date.from(now);
        Date expiresAt = Date.from(now.plusMillis(expiration));

        return Jwts.builder()
                .setSubject(user.getEmail())              // Identify user
                .claim("role", user.getRole())            // Optional: add role
                .setIssuedAt(issuedAt)
                .setExpiration(expiresAt)
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }


    public String extractEmail(String jwt) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(jwt)
                    .getBody()
                    .getSubject();   // subject = email
        } catch (JwtException e) {
            return null;
        }
    }

    public boolean isTokenValid(String jwt, User user) {
        try {
            String email = extractEmail(jwt);
            if (email == null) return false;

            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(jwt)
                    .getBody();

            boolean isExpired = claims.getExpiration().before(new Date());
            boolean emailMatches = email.equals(user.getEmail());

            return emailMatches && !isExpired;

        } catch (JwtException e) {
            return false;
        }
    }
}
