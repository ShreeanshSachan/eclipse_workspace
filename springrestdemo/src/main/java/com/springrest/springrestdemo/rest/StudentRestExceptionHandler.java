package com.springrest.springrestdemo.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class StudentRestExceptionHandler {

	@ExceptionHandler(StudentRequestException.class)
	public ResponseEntity<StudentErrorResponse> handleException(StudentRequestException obj){
		
		StudentErrorResponse ser = new StudentErrorResponse();
		
		ser.setCode(HttpStatus.NOT_FOUND.value());
		ser.setError(obj.getMessage());
		ser.setTimeStamp(System.currentTimeMillis());
		
		return new ResponseEntity<>(ser,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<StudentErrorResponse> handleGenericException(Exception obj){
		
		StudentErrorResponse error = new StudentErrorResponse();
		
		error.setCode(HttpStatus.BAD_REQUEST.value());
		error.setError(obj.getMessage());
		error.setTimeStamp(System.currentTimeMillis());
		
		return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);
	}
}
