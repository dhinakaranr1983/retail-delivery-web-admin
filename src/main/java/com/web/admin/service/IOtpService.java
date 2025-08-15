package com.web.admin.service;

public interface IOtpService {
    
    /**
     * Generate OTP for the given phone number
     * @param phoneNumber The phone number for which OTP needs to be generated
     * @return The generated OTP
     */
    String generateOtp(String phoneNumber);
    
    /**
     * Validate the OTP for the given phone number
     * @param phoneNumber The phone number
     * @param otp The OTP to validate
     * @return true if OTP is valid, false otherwise
     */
    boolean validateOtp(String phoneNumber, String otp);
    
    /**
     * Check if OTP exists for the given phone number
     * @param phoneNumber The phone number
     * @return true if OTP exists, false otherwise
     */
    boolean hasOtp(String phoneNumber);
    
    /**
     * Clear OTP for the given phone number
     * @param phoneNumber The phone number
     */
    void clearOtp(String phoneNumber);
}
