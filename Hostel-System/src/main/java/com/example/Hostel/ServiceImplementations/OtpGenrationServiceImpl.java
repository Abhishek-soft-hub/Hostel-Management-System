package com.example.Hostel.ServiceImplementations;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.Hostel.Exception.OtpServiceException;
import com.example.Hostel.entity.OtpGenration;
import com.example.Hostel.repository.OtpGenrationRepository;
import com.example.Hostel.service.EmailService;
import com.example.Hostel.service.OtpGenrationService;
import com.example.Hostel.service.UserService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class OtpGenrationServiceImpl implements OtpGenrationService {
	@Autowired
	OtpGenrationRepository otpRepo;
	@Autowired
	EmailService emailServices;

	public String createOtp() {
		return String.valueOf(new Random().nextInt(900000) + 100000);
	}

	@Override
	public String sendOtp(String Email) {
		String otp = createOtp();
		OtpGenration otpEntity = otpRepo.findByEmail(Email).orElse(new OtpGenration());
		otpEntity.setEmail(Email);
		otpEntity.setOtp(otp);
		otpEntity.setExpireTime(LocalDateTime.now().plusSeconds(59));

		otpRepo.save(otpEntity);

		emailServices.emailService(Email, otp);

		return "Otp send to Email successfully";
	}

	@Override
	public boolean verifyOtp(String email, String otp) {
		OtpGenration otpEntity = otpRepo.findByEmail(email)
				.orElseThrow(() -> new OtpServiceException("Otp Not Found", HttpStatus.BAD_REQUEST));

		if (otpEntity.getExpireTime().isBefore(LocalDateTime.now())) {
			otpRepo.deleteByEmail(email);
			throw new OtpServiceException("Otp Has Expired", HttpStatus.BAD_REQUEST);
		}

		if (!otpEntity.getOtp().equals(otp)) {
			throw new OtpServiceException("Otp Not Match", HttpStatus.BAD_REQUEST);
		}

		return true;

	}

}
