package com.codegnan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class UserRestController {
	// only admin can accsses this url
	@GetMapping("/admin")
	public String admin() {
		return "Welcome Admin";
	}

	// can accsses both admin and user
	@GetMapping("/user")
	public String user() {
		return "Hello user";
	}

	// it is open url anyone can accesses
	@GetMapping("/")
	public String welcome() {
		return "Welcome";
	}
}
