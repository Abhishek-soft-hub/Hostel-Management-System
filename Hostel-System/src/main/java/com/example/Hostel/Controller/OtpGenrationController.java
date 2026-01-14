package com.example.Hostel.Controller;

import java.net.ResponseCache;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Hostel.dtos.OtpGenrationDto;
import com.example.Hostel.dtos.VeryficationOtpDto;
import com.example.Hostel.entity.OtpGenration;
import com.example.Hostel.service.OtpGenrationService;

@RestController
public class OtpGenrationController {
	@Autowired
	OtpGenrationService service;

	@PostMapping("send")
	public ResponseEntity sendOtp(@RequestBody OtpGenrationDto dto) {
		service.sendOtp(dto.getEmail());
		return new ResponseEntity("Otp send sucessfully ", HttpStatus.OK);

	}

	@PostMapping("verify")
	public ResponseEntity verifyOtp(@RequestBody VeryficationOtpDto dto) {
		service.verifyOtp(dto.getEmail(), dto.getOtp());
		return new ResponseEntity("Otp Veryfied sucessfully", HttpStatus.OK);

	}

}
