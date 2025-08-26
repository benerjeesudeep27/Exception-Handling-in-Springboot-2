package com.springboot.exception.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller_1 {
	@GetMapping("/welcome")
	public String getWelcomeMessage() {
		int i = 10/0;
		return "Welcome to Springboot Exception";
	}
	
	
}
