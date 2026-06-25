package com.codegnan.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.codegnan.model.User;
import com.codegnan.repository.UserRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {
	private UserRepository userRepository;

	@Override
	public User addUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public User findByUserId(Integer userId) {
		return userRepository.findById(userId)
				.orElseThrow(() -> new RuntimeException("User Not Found In FB"));

	}

	@Override
	public List<User> findAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User updateUser(Integer userId, User user) {
		User dbUser = findByUserId(userId);
		dbUser.setFirstName(user.getFirstName());
		dbUser.setLastName(user.getLastName());
		dbUser.setEmail(user.getEmail());
		dbUser.setPhone(user.getPhone());
		return userRepository.save(dbUser);
	}

	@Override
	public void deleteUser(Integer userId) {
		User user = findByUserId(userId);
		userRepository.delete(user);
		System.out.println("User With Id : " + userId + " deleted succesfully");

	}

}
