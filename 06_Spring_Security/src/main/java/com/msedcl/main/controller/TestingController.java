package com.msedcl.main.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("testingapi")
public class TestingController {

	@GetMapping("test")
	public ResponseEntity<String> greet() {
		return ResponseEntity.status(HttpStatus.OK).body("It's working");
	}
}
