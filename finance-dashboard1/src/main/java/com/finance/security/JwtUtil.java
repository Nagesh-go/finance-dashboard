package com.finance.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${app.jwt.secret}")
    private String secret;

    @Value("${app.jwt.expiration}")
    private long expirationMs;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    // Generate a token for the given email
    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email)                          // changed from setSubject()
                .issuedAt(new Date())                   // changed from setIssuedAt()
                .expiration(new Date(System.currentTimeMillis() + expirationMs))  // changed from setExpiration()
                .signWith(getSigningKey())
                .compact();
    }

    // Extract email from token
    public String extractEmail(String token) {
        return Jwts.parser()                            // changed from parserBuilder()
                .verifyWith(getSigningKey())            // changed from setSigningKey()
                .build()
                .parseSignedClaims(token)              // changed from parseClaimsJws()
                .getPayload()                          // changed from getBody()
                .getSubject();
    }

    // Check if token is valid
    public boolean isTokenValid(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}