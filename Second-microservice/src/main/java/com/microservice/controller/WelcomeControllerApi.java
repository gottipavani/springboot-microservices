package com.microservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeControllerApi {
	//http:localhost:9092/message
	@GetMapping("/message")
	public String getMessage() {
		return "welcome second microservices";
	}


}
