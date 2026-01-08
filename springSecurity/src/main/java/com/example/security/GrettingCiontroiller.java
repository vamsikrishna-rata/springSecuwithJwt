package com.example.security;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class GrettingCiontroiller {
	
	@GetMapping("/hi")
	public String hello() {
		return "hello world";
	}
	@PreAuthorize("hasRole('USER')")
	@GetMapping("/user")
	public String helloUser() {
		return "hello world";
	}
	@PreAuthorize("hasRole('ADMIN')")
	//this annotation is used check the authentication before the method execution using role.
	@GetMapping("/admin")
	public String helloAdmin() {
		return "hello world";
	}

}
