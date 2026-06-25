package com.codegnan.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgRestController {
	@GetMapping("/")
	public String welcome() {
		return "welcome to codegnan it solutions Pvt Ltd";
	}
}
