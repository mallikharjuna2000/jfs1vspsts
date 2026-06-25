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

import com.codegnan.dto.UserDto;
import com.codegnan.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {
	private UserService userService;
	private static final Logger log = LoggerFactory.getLogger(UserController.class);

// Create User
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "creating anew user")
	public UserDto createUser(@Valid @RequestBody UserDto userDto) {
		log.info("creatinmg user with email {} : ", userDto.getEmailAddress());
		return userService.saveUser(userDto);
	}

	@GetMapping("/{userId}")
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Get User By ID")
	public UserDto getUser(@PathVariable Integer userId) {
		log.info("Fetching User with id : {} ", userId);
		return userService.findByUserId(userId);
	}

	@GetMapping
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Get all Users")
	public List<UserDto> getAllUsers() {
		log.info("fetching all users");
		return userService.findAllUsers();
	}

	@PutMapping("/{userId}")
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Update user By Id")
	public UserDto updateUser(@PathVariable Integer userId, @RequestBody UserDto userDto) {
		log.info("update the user by id {} ", userId);
		return userService.updateUser(userId, userDto);
	}

	@PatchMapping("/{userId}")
	@ResponseStatus(HttpStatus.OK)
	@Operation(summary = "Patch User partial updation")
	public UserDto patchUser(@PathVariable Integer userId, @RequestBody UserDto userDto) {
		log.info("Patch User By Id : {} ", userId);
		return userService.patchUser(userId, userDto);
	}

	@DeleteMapping("/{userId}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Operation(summary = "Delete user by ID")
	public void deleteUser(@PathVariable Integer userId) {
		log.info("Deleting User with ID {} ", userId);
		userService.deleteByUserId(userId);
	}

	@PostMapping("/bulk")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Creating Multiple Users")
	public List<UserDto> createUsers(@RequestBody List<@Valid UserDto> userDtos) {
		log.info("Creating Users in Bulk {}  ", userDtos.size());
		return userService.saveAllUsers(userDtos);
	}
}
