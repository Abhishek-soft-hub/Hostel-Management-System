package com.example.Hostel.ServiceImplementations;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.example.Hostel.Exception.BookingServiceException;
import com.example.Hostel.Exception.PayementServiceException;
import com.example.Hostel.dtos.PaymentDto;
import com.example.Hostel.entity.Booking;
import com.example.Hostel.entity.Payment;
import com.example.Hostel.repository.BookingRepository;
import com.example.Hostel.repository.PaymentRepository;
import com.example.Hostel.service.PayementService;
import com.example.Hostel.Constants.Error;

@Service
public class PaymentServiceImpl implements PayementService {

	@Autowired
	PaymentRepository paymentRepo;
	@Autowired
	BookingRepository bookingRepo;

	@Override
	public void savePayment(PaymentDto dto) {

		Optional<Booking> o = bookingRepo.findById(dto.getBookId());

		if (o.isEmpty()) {
			throw new BookingServiceException(Error.BOOKING_AVAILABILITY, HttpStatus.BAD_REQUEST);
		}
		Payment payment = new Payment();
		Booking obj = o.get();
		payment.setAmount(dto.getAmount());
		payment.setPaymentMethod(o.get().getPaymentMethod());
		payment.setStatus(dto.getStatus());
		payment.setBooking(obj);

		paymentRepo.save(payment);

	}

	@Override
	public Payment getPayment(int id) {
		if (paymentRepo.findById(id).isEmpty()) {
			throw new PayementServiceException(Error.PAYMENT_ERROR, HttpStatus.BAD_REQUEST);
		}
		return paymentRepo.findById(id).get();
	}

	@Override
	public List<Payment> getPayments() {
		if (paymentRepo.findAll().isEmpty()) {
			throw new PayementServiceException(Error.PAYMENT_ERROR, HttpStatus.BAD_REQUEST);
		}
		return paymentRepo.findAll();
	}

}
