package com.tejait.batch16.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.batch16.model.Employee;
import com.tejait.batch16.service.FileService;

@RestController
@RequestMapping("file")
public class FileController {
	FileService service;
	@PostMapping("upload")
	public ResponseEntity<String>uploadFile(@RequestParam Employee emp){
		Employee uploadFile=Service.uploadFile(emp);
		return new ResponseEntity<>(uploadFile,HttpStatus.OK);
	}
		
	

}
