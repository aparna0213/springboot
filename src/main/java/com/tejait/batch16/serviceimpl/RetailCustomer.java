package com.tejait.batch16.serviceimpl;

import org.springframework.stereotype.Service;

import com.tejait.batch16.service.CustomerService;
@Service("retail")

public class RetailCustomer implements CustomerService {

	@Override
	public String getCustomerType() {
	
		return "Retail Customer";
	}
	

}
