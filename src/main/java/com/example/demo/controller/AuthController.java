package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User;
import com.example.demo.service.Userservice;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private Userservice userservice;
	
	@PostMapping("/register")
	public String register(@RequestBody User user)
	{
		userservice.addUser(user);
		return "register successfully";
	}
	
	@GetMapping("/home")
	public String home()
	{
		return "This is my Home Page";
	}
	
	@GetMapping("/admin")
	public String admin()
	{
		return "This is my admin page";
	}
}
