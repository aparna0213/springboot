package com.tejait.batch16.exceptions;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice//spring boot will recognize this is global exception class
public class GlobalExceptionHandler {
	//it will catch all exceptions in spring boot application
	@ExceptionHandler(IdNotFoundException.class)
	public ResponseEntity<ErrorDetails>IdNotFoundException(HttpServletRequest request){
		ErrorDetails errorDetails=new ErrorDetails(new Date(), 410, "id not found", "the given id is not fount",request.getRequestURI());
		return new ResponseEntity<>(errorDetails,HttpStatus.BAD_REQUEST);
		
	}
	@ExceptionHandler(DetailsAlreadyExists.class)
	public ResponseEntity<ErrorDetails>DetailsAlreadyExists(HttpServletRequest request){
		ErrorDetails errorDetails=new ErrorDetails(new Date(), 412, "details already exists ", "the given id is not fount", request.getRequestId());
		return new ResponseEntity<>(errorDetails,HttpStatus.BAD_REQUEST);
		
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorDetails>globalExceptionMethod(HttpServletRequest request){
		ErrorDetails errorDetails=new ErrorDetails(new Date(), 420, "Exception occured ", "something went wrong", request.getRequestURI());
		return new ResponseEntity<>(errorDetails,HttpStatus.BAD_REQUEST);
		
	}
	@ExceptionHandler(MobileAlredyExists.class)
	public ResponseEntity<ErrorDetails>mobileAlredyExisted(HttpServletRequest request){
		ErrorDetails errorDetails=new ErrorDetails(new Date(), 421, "Mobile Number is Alredy Exists", "the given mobile number is exists", request.getRequestId());
		return new ResponseEntity<>(errorDetails,HttpStatus.BAD_REQUEST);
		
	}
	@ExceptionHandler(MailIdExists.class)
	public ResponseEntity<ErrorDetails>mailIdAlredyExists(HttpServletRequest request){
		ErrorDetails errorDetails=new ErrorDetails(new Date(), 422, "Mail Id is Alredy ", "the given mail id is exists", request.getRequestURI());
		return new ResponseEntity<>(errorDetails,HttpStatus.BAD_REQUEST);
		
	}
	
	
	
}
