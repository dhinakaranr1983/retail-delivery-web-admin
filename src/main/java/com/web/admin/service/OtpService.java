package com.web.admin.service;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Random;

@Service
public class OtpService implements IOtpService {
    
    // In-memory storage for OTPs (in production, use Redis or database)
    private final Map<String, String> otpStorage = new ConcurrentHashMap<>();
    private final Random random = new Random();

    @Override
    public String generateOtp(String phoneNumber) {
        // Generate a 6-digit OTP
        String otp = String.format("%06d", random.nextInt(1000000));
        
        // Store OTP with phone number as key
        otpStorage.put(phoneNumber, otp);
        
        // In a real application, you would integrate with SMS service here
        // For now, we'll just log the OTP
        System.out.println("OTP generated for " + phoneNumber + ": " + otp);
        
        return otp;
    }

    @Override
    public boolean validateOtp(String phoneNumber, String otp) {
        String storedOtp = otpStorage.get(phoneNumber);
        
        if (storedOtp != null && storedOtp.equals(otp)) {
            // Remove OTP after successful validation
            otpStorage.remove(phoneNumber);
            return true;
        }
        
        return false;
    }

    @Override
    public boolean hasOtp(String phoneNumber) {
        return otpStorage.containsKey(phoneNumber);
    }

    @Override
    public void clearOtp(String phoneNumber) {
        otpStorage.remove(phoneNumber);
    }
}
