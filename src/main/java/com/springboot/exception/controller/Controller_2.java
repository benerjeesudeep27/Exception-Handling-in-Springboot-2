package com.springboot.exception.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller_2 {
	
	@GetMapping("/custom")
	public String getDemoMessage() {
		String str = null;
		str.length();
		return "Hello Dear! How are you ?";
	}
}
