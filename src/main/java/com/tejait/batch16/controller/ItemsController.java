package com.tejait.batch16.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tejait.batch16.model.Items;
import com.tejait.batch16.service.ItemsService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RequestMapping("Items")
@RestController
public class ItemsController {
	ItemsService service;
	@PostMapping("save")
	public ResponseEntity<Items>saveItems(@RequestBody Items items){
		Items savedItems=service.saveItems(items);
		return new ResponseEntity<Items>(savedItems,HttpStatus.CREATED);
	}

}
