package com.springboot.exception.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.exception.entity.UserNotFoundException;

@RestController
public class UserController {
	
	@GetMapping("/user/{uid}")
	public String getUserName(@PathVariable("uid") int UserId){
		if(UserId <= 100) {
			return "Sudeep Banerjee";
		}else {
			throw new UserNotFoundException("Invalid User Id");
		}
	}
	
}
