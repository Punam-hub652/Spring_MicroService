package com.msedcl.main.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/adminapi")
public class AdminController {

	@GetMapping
	public ResponseEntity<String> getAdminDetails() {
		return ResponseEntity.status(HttpStatus.OK).body("Hello Admin");
	}
}
