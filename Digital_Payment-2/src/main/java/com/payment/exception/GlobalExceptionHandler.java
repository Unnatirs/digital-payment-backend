package com.payment.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.payment.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(AccountNotFoundException.class)
	public ResponseEntity<ApiResponse<String>> handleAccountNotFound(
	        AccountNotFoundException ex) {

	    ApiResponse<String> response =
	            new ApiResponse<>("FAILED", ex.getMessage(), null);

	    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(InsufficientBalanceException.class)
	public ResponseEntity<ApiResponse<String>> handleBalanceException(
	        InsufficientBalanceException ex) {

	    ApiResponse<String> response =
	            new ApiResponse<>("FAILED", ex.getMessage(), null);

	    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}
}
