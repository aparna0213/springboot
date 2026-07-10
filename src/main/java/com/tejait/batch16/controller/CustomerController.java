package com.tejait.batch16.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.batch16.dto.CustomerRequestDto;
import com.tejait.batch16.dto.CustomerResponseDto;
import com.tejait.batch16.service.CustomerDtoService;

@RestController
@RequestMapping("customer")
public class CustomerController {
	@Autowired
	CustomerDtoService service;
	@PostMapping("save")
	public ResponseEntity<CustomerResponseDto>saveCustomerCardData(@RequestBody CustomerRequestDto request){
		CustomerResponseDto response=service.saveCustomerCardData(request);
	return new ResponseEntity<CustomerResponseDto>(response, HttpStatus.CREATED);
		
		
	}
	
	

}
