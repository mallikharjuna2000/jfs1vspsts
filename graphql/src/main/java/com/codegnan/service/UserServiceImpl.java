package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.model.User;
import com.codegnan.repository.UserRepository;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService{
private UserRepository userRepository;
	@Override
	public List<User> findAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User findByUserId(Integer userId) {
		return userRepository.findById(userId)
				.orElseThrow(()->new RuntimeException
						("User Not Found"));
	}

}
