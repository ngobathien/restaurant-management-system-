package com.restaurant.backend.auth.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OtpService {
    private final PasswordEncoder otpEncoder;

    // Generate a random 6-digit OTP
    public String generateOtp() {
        String otp = String.format("%06d", ((int) (Math.random() * 1_000_000)));
        return otp;
    }

    // Hash the OTP before storing it in the database
    public String hashOtp(String otp) {
        return otpEncoder.encode(otp);
    }

    // Verify the raw OTP against the hashed OTP
    public boolean verifyOtp(String otp, String hashOtp) {
        return otpEncoder.matches(otp, hashOtp);
    }

}
