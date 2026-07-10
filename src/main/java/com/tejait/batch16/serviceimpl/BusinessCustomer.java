package com.tejait.batch16.serviceimpl;

import org.springframework.stereotype.Service;

import com.tejait.batch16.service.CustomerService;
@Service("business")
public class BusinessCustomer implements CustomerService{

	@Override
	public String getCustomerType() {

		return "Business Customer";
	}

}
