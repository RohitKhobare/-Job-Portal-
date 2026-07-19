package com.talentbridge.util;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.SignatureAlgorithm;

import java.security.Key;
import java.util.Date;

public class JwtUtil {
    private static final long EXP = 1000L * 60 * 60 * 24; // 1 day

    private static final Key KEY;

    static {
        String secret = System.getenv().getOrDefault("JWT_SECRET", "");
        if (secret != null && secret.getBytes().length >= 32) {
            KEY = Keys.hmacShaKeyFor(secret.getBytes());
        } else {
            // generate a secure random key for development if env var missing or too short
            System.err.println("WARNING: Using generated JWT key for development. Set JWT_SECRET env var for persistent tokens.");
            KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        }
    }

    private static Key signingKey() {
        return KEY;
    }

    public static String generateToken(String subject) {
        return Jwts.builder()
                .setSubject(subject)
                .setExpiration(new Date(System.currentTimeMillis() + EXP))
                .signWith(signingKey())
                .compact();
    }

    public static String getSubject(String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(signingKey()).build()
                .parseClaimsJws(token).getBody();
        return claims.getSubject();
    }

    public static boolean validate(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(signingKey()).build().parseClaimsJws(token);
            return true;
        } catch (JwtException | IllegalArgumentException ex) {
            return false;
        }
    }
}
