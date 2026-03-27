package com.msedcl.main.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customerapi")
public class CustomerController {
	
	@GetMapping
	public ResponseEntity<String> getCustomerDetails() {
		return ResponseEntity.status(HttpStatus.OK).body("Hello customer");
	}

}
