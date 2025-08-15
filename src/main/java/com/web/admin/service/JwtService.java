package com.web.admin.service;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService implements IJwtService {
    
    @Value("${jwt.secret}")
    private String secret;
    
    @Value("${jwt.access-token.validity}")
    private String accessTokenValidity;
    
    @Value("${jwt.refresh-token.validity}")
    private String refreshTokenValidity;
    
    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    
    private long parseDuration(String duration) {
        if (duration.endsWith("h")) {
            return Long.parseLong(duration.substring(0, duration.length() - 1)) * 60 * 60 * 1000;
        } else if (duration.endsWith("d")) {
            return Long.parseLong(duration.substring(0, duration.length() - 1)) * 24 * 60 * 60 * 1000;
        } else if (duration.endsWith("m")) {
            return Long.parseLong(duration.substring(0, duration.length() - 1)) * 60 * 1000;
        } else if (duration.endsWith("s")) {
            return Long.parseLong(duration.substring(0, duration.length() - 1)) * 1000;
        }
        return Long.parseLong(duration) * 1000; // Default to milliseconds
    }
    
 
    @Override
    public String generateAccessToken(String phoneNumber, String userType) {
        long validity = parseDuration(accessTokenValidity);
        Date now = new Date();
        Date expiry = new Date(now.getTime() + validity);
        
        return Jwts.builder()
                .subject(phoneNumber)
                .issuedAt(now)
                .expiration(expiry)
                .claim("userType", userType)
                .signWith(getSigningKey())
                .compact();
    }
    

    @Override
    public String generateRefreshToken(String phoneNumber, String userType) {
        long validity = parseDuration(refreshTokenValidity);
        Date now = new Date();
        Date expiry = new Date(now.getTime() + validity);
        
        return Jwts.builder()
                .subject(phoneNumber)
                .issuedAt(now)
                .expiration(expiry)
                .claim("type", "refresh")
                .claim("userType", userType)
                .signWith(getSigningKey())
                .compact();
    }
    
    @Override
    public String validateAccessToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            
            // Check if it's not a refresh token
            if (claims.get("type") != null) {
                return null;
            }
            
            return claims.getSubject();
        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }
    
    @Override
    public String validateRefreshToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            
            // Check if it's a refresh token
            if (!"refresh".equals(claims.get("type"))) {
                return null;
            }
            
            return claims.getSubject();
        } catch (JwtException | IllegalArgumentException e) {
            return null;
        }
    }
    
    @Override
    public boolean isTokenExpired(String token) {
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            
            return claims.getExpiration().before(new Date());
        } catch (JwtException | IllegalArgumentException e) {
            return true;
        }
    }

    @Override
    public long getTokenExpiry(String token) {
        try {
            Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
            return claims.getExpiration().getTime();
        } catch (Exception e) {
            return 0L;
        }
    }

    @Override
    public String extractUserType(String token) {
        try {
            Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
            Object userType = claims.get("userType");
            return userType != null ? String.valueOf(userType) : null;
        } catch (Exception e) {
            return null;
        }
    }
}
