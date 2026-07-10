package com.tejait.batch16.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("restTest")
public class RestTemplateController {
	@Autowired
	RestTemplate resttemplate;
	@GetMapping("name")
	public String getname() {
	String tagline=resttemplate.getForObject("http://localhost:8081/rest/tagline", String.class);
		return "teja It ".concat(tagline);
		
	}

}
