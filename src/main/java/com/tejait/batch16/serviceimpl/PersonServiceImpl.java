package com.tejait.batch16.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tejait.batch16.dto.PersonItemsDto;
import com.tejait.batch16.exceptions.IdNotFoundException;
import com.tejait.batch16.model.Items;
import com.tejait.batch16.model.Person;
import com.tejait.batch16.repository.ItemsRepository;
import com.tejait.batch16.repository.PersonRepository;
import com.tejait.batch16.service.PersonService;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@Service
public class PersonServiceImpl implements PersonService{

	PersonRepository repository;
    ItemsRepository itemsRepository;
	@Override
	public Person savePersonPan(Person person) {
    if(person.getPan()!=null) {
    	person.getPan().setPerPan(person);//foreign  key
    }
		return repository.save(person);
	}

	@Override
	public Person savePersonItemsMapping(PersonItemsDto dto) {
	Person person=repository.findById(dto.getPersonId()).orElseThrow(IdNotFoundException ::new);
	List<Integer>list=dto.getItems();
	List<Items>itemslist=itemsRepository.findAllById(list);
	person.setItems(itemslist);
		return repository.save(person);
	}

}
