package com.tejait.batch16.file;

import java.io.IOException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("employee1")
@AllArgsConstructor
public class Employee1Controller {
	
Employee1Service service;
	
	@PostMapping("saveemp")
	public ResponseEntity<Employee1Model> saveEmp(@RequestBody Employee1Model emp) throws IOException{
		Employee1Model savedEmp=service.saveEmp(emp);
		return new ResponseEntity<Employee1Model>(savedEmp,HttpStatus.CREATED);
		
	}
	

}

