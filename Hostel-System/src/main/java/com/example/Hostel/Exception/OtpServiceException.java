package com.example.Hostel.Exception;

import org.springframework.http.HttpStatus;

public class OtpServiceException extends RuntimeException {

	private String getMessage;
	private HttpStatus getHttpStatus;

	@Override
	public String getMessage() {
		// TODO Auto-generated method stub
		return super.getMessage();
	}

	public HttpStatus getHttpStatus() {
		return getHttpStatus;
	}

	public OtpServiceException(String getMessage, HttpStatus getHttpStatus) {
		super();
		this.getMessage = getMessage;
		this.getHttpStatus = getHttpStatus;
	}

}
