package com.tejait.batch16.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.batch16.service.CustomerService;

@RestController
@RequestMapping("qualifier")
public class QualifierController {
	@Qualifier("business")
	@Autowired
	CustomerService service;
	@GetMapping("customer")
	public String getCustomerType() {
		return service.getCustomerType();
	}

}
