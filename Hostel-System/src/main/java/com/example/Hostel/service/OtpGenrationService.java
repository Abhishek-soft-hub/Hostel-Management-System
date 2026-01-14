package com.example.Hostel.service;

public interface OtpGenrationService {
	
 public String sendOtp(String Email);
 public boolean verifyOtp(String email, String otp);

}
