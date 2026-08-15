package com.restaurant.backend.auth.service;

public class OtpService {
    //    generate OTP with 6 digit
    public String generateOtp() {
        String otp = String.format("%06d", ((int) (Math.random() * 1_000_000)));
        return otp;
    }


}
