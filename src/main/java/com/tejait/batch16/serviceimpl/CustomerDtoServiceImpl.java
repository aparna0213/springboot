package com.tejait.batch16.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tejait.batch16.dto.CustomerRequestDto;
import com.tejait.batch16.dto.CustomerResponseDto;
import com.tejait.batch16.model.CardDtls;
import com.tejait.batch16.model.Customer;
import com.tejait.batch16.repository.CardsRepository;
import com.tejait.batch16.repository.CustomerRepository;
import com.tejait.batch16.service.CustomerDtoService;
@Service
public class CustomerDtoServiceImpl  implements CustomerDtoService{
	@Autowired
	CustomerRepository customerRepository;
	
	@Autowired
	CardsRepository cardsRepository;

	@Override
	public CustomerResponseDto saveCustomerCardData(CustomerRequestDto request) {
		
		
		Customer c1=new Customer();
		c1.setName(request.getName());
		c1.setAddress(request.getAddress());
		
		CardDtls cd=new CardDtls();
		cd.setCardNum(request.getCardNum());
		cd.setCardType(request.getCardType());
		cd.setCvv(request.getCvv());
		cd.setPin(request.getPin());
		
		//save obj
		Customer cust=customerRepository.save(c1);
		CardDtls card=cardsRepository.save(cd);
		
		CustomerResponseDto response=new CustomerResponseDto();
		response.setCustomerId(cust.getCid());
		response.setCustomerName(cust.getName());
		response.setAddress(cust.getAddress());
		
		response.setCardId(card.getCdid());
		response.setCardNum(card.getCardNum());
		response.setCardType(card.getCardType());
		
	
		return response;

	}
}
