package com.example.Oauth2.O.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class APIController {
	
	
	@GetMapping("/public")
	public String publicc() {
		return "PUBLIC ENDPOINT";
	}
	
	
	@GetMapping("/private")
	public String privatee() {
		
		return "AUTHENTICATED....";
	}

}
