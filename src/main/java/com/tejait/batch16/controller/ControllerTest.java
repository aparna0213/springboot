package com.tejait.batch16.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
// component classes are stereotype 
//componenet classes--@controller,@service,@repository,@component
//@Controller
@RestController//@controller+@requestbody
@RequestMapping("controller")
public class ControllerTest {
  //@ResponseBody
	@GetMapping("test")
	public String test() {
		return "test";
		
	}
	

}
