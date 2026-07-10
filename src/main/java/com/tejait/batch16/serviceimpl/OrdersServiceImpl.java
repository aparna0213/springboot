package com.tejait.batch16.serviceimpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tejait.batch16.dto.OrdersDto;
import com.tejait.batch16.exceptions.IdNotFoundException;
import com.tejait.batch16.model.Orders;
import com.tejait.batch16.model.Person;
import com.tejait.batch16.repository.OrdersRepository;
import com.tejait.batch16.repository.PersonRepository;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@Service
public class OrdersServiceImpl implements com.tejait.batch16.service.OrdersService {
OrdersRepository ordersRepository;
PersonRepository personRepository;
	@Override
	public List<Orders> saveOrders(OrdersDto dto) {
		Person person=personRepository.findById(dto.getPersonId()).orElseThrow(IdNotFoundException::new);
		List<Orders> orderslist=dto.getOrders();
		for(Orders ord:orderslist) {
			ord.setOrdPer(person);
		}
		//return Ordersrepository.saveAll(ordlist);
		return ordersRepository.saveAll(orderslist);
	}
	
	

}