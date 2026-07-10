package com.tejait.batch16.serviceimpl;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.tejait.batch16.model.Items;
import com.tejait.batch16.repository.ItemsRepository;
import com.tejait.batch16.repository.PersonRepository;
import com.tejait.batch16.service.ItemsService;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@Repository
@Service
public class ItemsServiceImpl implements  ItemsService {
      ItemsRepository repository;
      PersonRepository personRepository;
	@Override
	public Items saveItems(Items items) {
		return repository.save(items);
	}

}
