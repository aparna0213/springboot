package com.tejait.batch16.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.batch16.dto.PersonItemsDto;
import com.tejait.batch16.model.Person;
import com.tejait.batch16.service.PersonService;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@RestController
@RequestMapping("Person")
public class PersonController {
	PersonService service;
	@PostMapping("savePersonPan")
public	ResponseEntity<Person> savePersonPan(@RequestBody Person person){
		Person savedPerson=service.savePersonPan(person);
	return new ResponseEntity<Person>(savedPerson,HttpStatus.CREATED);
	
}
	@PostMapping("mapPersontoItems")
	public ResponseEntity<Person>mapPersontoitems(@RequestBody PersonItemsDto dto){
		Person person=service.savePersonItemsMapping(dto);
		return new ResponseEntity<Person>(person,HttpStatus.CREATED);
	}
}
