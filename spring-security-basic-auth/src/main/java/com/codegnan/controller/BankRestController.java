package com.codegnan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BankRestController {
	@GetMapping("/balance")
public String balance() {
	return "your account balance is 7000.80 INR";
}
	@GetMapping("/transfer")
	public String atmTransfer() {
		return "your amount transfer successfully";
	}
	@GetMapping("/login-check")
	public String login() {
		return "Your Lgin Success";
	}
	@GetMapping("/contact")
	public String getContactInfo() {
		return "Contact Us :: abc@bank.com";
	}
}
