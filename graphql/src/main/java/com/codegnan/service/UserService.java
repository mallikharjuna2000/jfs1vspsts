package com.codegnan.service;

import java.util.List;

import com.codegnan.model.User;

public interface UserService {
	List<User> findAllUsers();

	User findByUserId(Integer userId);
}
