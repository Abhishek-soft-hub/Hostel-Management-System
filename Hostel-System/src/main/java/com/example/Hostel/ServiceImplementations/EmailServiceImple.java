package com.example.Hostel.ServiceImplementations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.Hostel.service.EmailService;
import com.example.Hostel.service.OtpGenrationService;

@Service
public class EmailServiceImple implements EmailService {

	@Autowired
	JavaMailSender javaMailSender;

	@Override
	public void emailService(String email, String otp) {

		SimpleMailMessage mail = new SimpleMailMessage();
		mail.setTo(email);
		mail.setSubject("Use this Otp");
		mail.setText(otp + " This Otp will expire in 5 minute ");

		javaMailSender.send(mail);
	}

}
