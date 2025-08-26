package com.springboot.exception.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.springboot.exception.entity.ApplicationExceptionEntity;
import com.springboot.exception.entity.UserNotFoundException;

@RestControllerAdvice
//@ControllerAdvice
//Return the exception in the form of JSON to the developer
public class ApplicationException {
	@ExceptionHandler(value = Exception.class)
	public ResponseEntity<ApplicationExceptionEntity> getExceptionMessage(Exception exception){
		ApplicationExceptionEntity appException = new ApplicationExceptionEntity();
		appException.setExpCode("SBI007");
		appException.setExpMessage(exception.getMessage());
		appException.setExpDateTime(LocalDateTime.now());
		return new ResponseEntity<>(appException, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(value = UserNotFoundException.class)
	public ResponseEntity<ApplicationExceptionEntity> getUserNotFoundMessage(Exception exception){
		ApplicationExceptionEntity appException = new ApplicationExceptionEntity();
		appException.setExpCode("SBI0010");
		appException.setExpMessage(exception.getMessage());
		appException.setExpDateTime(LocalDateTime.now());
		return new ResponseEntity<>(appException, HttpStatus.BAD_REQUEST);
	}
}
