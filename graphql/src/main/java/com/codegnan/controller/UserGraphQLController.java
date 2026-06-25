package com.codegnan.controller;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.codegnan.model.User;
import com.codegnan.service.UserService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Controller
public class UserGraphQLController {
	private final UserService userService;

	@QueryMapping
	public List<User> findAllUsers() {
		return userService.findAllUsers();
	}

	@QueryMapping
	public User findUserById(@Argument Integer userId) {
		return userService.findByUserId(userId);
	}
}
