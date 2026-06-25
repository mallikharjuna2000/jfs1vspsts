package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.model.User;
import com.codegnan.service.UserService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
	private final UserService userService;
	private static final Logger log = LoggerFactory.getLogger(UserController.class);

	// Post: http://localhost:9090/api/users
	@PostMapping
	@ResponseStatus(code = HttpStatus.CREATED) // 201
	public User createUser(@RequestBody User user) {
		log.info("UserController:: createUser{}  ", user.getEmail());
		return userService.addUser(user);
	}

	@GetMapping
	public List<User> fetchAllUsers() {
		log.info("UserController:: fetch ALL Users");
		return userService.findAllUsers();
	}

	@GetMapping("/{userId}")
	public User fetchUser(@PathVariable Integer userId) {
		log.info("UserController:: fetchUser{} ", userId);
		return userService.findByUserId(userId);
	}

	@PutMapping("/{userId}")
	public User update(@PathVariable Integer userId, @RequestBody User user) {
		log.info("UserController:: update for{} {} ", userId, user.getFirstName());
		return userService.updateUser(userId, user);
	}

	@DeleteMapping("/{userId}")
	@ResponseStatus(code = HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Integer userId) {
		log.info("UserController:: delete for{} ", userId);
		userService.deleteUser(userId);
	}
	@PatchMapping("/{userId}")
	public User patchUser(@PathVariable Integer userId,
	                      @RequestBody User user) {

	    log.info("UserController:: patchUser for {}", userId);

	    return userService.patchUser(userId, user);
	}
}
