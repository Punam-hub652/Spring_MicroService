package com.msedcl.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.msedcl.main.security.JwtUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("auth")

public class AuthController {

	@Autowired
	private JwtUtil jwtUtil;

	@GetMapping("token/{userName}")
	public String generateToken(@PathVariable String userName) {
		log.info("Token generated for user :: " + userName);
		return jwtUtil.generateToken(userName);
	}
}
