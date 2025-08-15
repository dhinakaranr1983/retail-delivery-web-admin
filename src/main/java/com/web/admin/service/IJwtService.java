package com.web.admin.service;

public interface IJwtService {
    
 
    /**
     * Generate JWT access token for the given phone number and user type
     */
    String generateAccessToken(String phoneNumber, String userType);
    

    /**
     * Generate refresh token for the given phone number and user type
     */
    String generateRefreshToken(String phoneNumber, String userType);
    
    /**
     * Validate JWT access token
     * @param token The JWT token to validate
     * @return The phone number from the token if valid, null otherwise
     */
    String validateAccessToken(String token);
    
    /**
     * Validate refresh token
     * @param token The refresh token to validate
     * @return The phone number from the token if valid, null otherwise
     */
    String validateRefreshToken(String token);
    
    /**
     * Check if token is expired
     * @param token The token to check
     * @return true if token is expired, false otherwise
     */
    boolean isTokenExpired(String token);

    /**
     * Get token expiry time in millis
     */
    long getTokenExpiry(String token);

    /**
     * Extract userType claim from the token if present
     * @param token The JWT token
     * @return userType value or null if absent/invalid
     */
    String extractUserType(String token);
}
