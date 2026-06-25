package com.codegnan.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.model.AuthenticationRequest;
import com.codegnan.model.AuthenticationResponse;
import com.codegnan.security.MyUserDetailsService;
import com.codegnan.util.JwtUtil;

/**
 * REST controller for authentication and secured APIs
 */
@RestController
public class MyRestController {

	@Autowired
	private AuthenticationManager authManager;

	@Autowired
	private MyUserDetailsService userDetailsService;

	@Autowired
	private JwtUtil jwtUtil;

	/**
	 * LOGIN API URL: /authenticate Method: POST Input: username & password Output:
	 * JWT token
	 */
	@PostMapping("/authenticate")
	public ResponseEntity<?> authenticate(@RequestBody AuthenticationRequest request) throws Exception {

		// 1️⃣ Authenticate username & password
		try {
			authManager.authenticate(
					new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
		} catch (Exception e) {
			// Invalid credentials
			throw new Exception("Invalid Credentials");
		}

		// 2️⃣ Load user details
		UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());

		// 3️⃣ Generate JWT token
		String jwt = jwtUtil.generateToken(userDetails);

		// 4️⃣ Send token as response
		return new ResponseEntity<>(new AuthenticationResponse(jwt), HttpStatus.OK);
	}

	/**
	 * SAMPLE SECURED API Requires JWT token
	 */
	@GetMapping("/hello")
	public String hello() {
		return "Hello! JWT authentication successful.";
	}
}
