package com.example.CTS_Backend.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.LocalDateTime;
import java.util.Date;

@Service
public class JwtService {
    private static final String SECRET = "mothmothegaarkelegammatmadhichal";

    public String generateToken(String email) {
        return Jwts.builder().
                subject(email).
                issuedAt(new Date()).
                expiration(new Date(System.currentTimeMillis() * 86400000)).
                signWith(Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8))).
                compact();

    }

    public String extractUsername(String token) {

        return Jwts.parser().
                verifyWith(Keys.hmacShaKeyFor(SECRET.getBytes(StandardCharsets.UTF_8))).
                build().
                parseSignedClaims(token).
                getPayload().
                getSubject();
    }

    public boolean isTokenValid(String token, String email) {
        return extractUsername(token).equals(email);
    }
}
