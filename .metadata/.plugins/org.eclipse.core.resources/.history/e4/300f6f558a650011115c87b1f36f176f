package com.codegnan.service;

import java.util.List;
import java.util.Optional;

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
		Optional<User> optional = userRepository.findById(userId);
		if (optional.isPresent()) {
			return optional.get();
		} else {
			throw new RuntimeException("User Not Found In DB");
		}
	}

	@Override
	public void deleteUser(Integer userId) {
		User dbUser = findByUserId(userId);
		userRepository.deleteById(userId);
	}

	@Override
	public User updateUser(Integer userId, User user) {
		User dbUser = findByUserId(userId);
		dbUser.setFirstName(user.getFirstName());
		dbUser.setLastName(user.getLastName());
		dbUser.setEmail(user.getEmail());
		dbUser.setMobile(user.getMobile());
		userRepository.save(dbUser);
		return dbUser;
	}

	@Override
	public List<User> findAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User patchUser(Integer userId, User user) {

		User dbUser = findByUserId(userId);

		if (user.getFirstName() != null) {
			dbUser.setFirstName(user.getFirstName());
		}

		if (user.getLastName() != null) {
			dbUser.setLastName(user.getLastName());
		}

		if (user.getEmail() != null) {
			dbUser.setEmail(user.getEmail());
		}

		if (user.getMobile() != null) {
			dbUser.setMobile(user.getMobile());
		}

		return userRepository.save(dbUser);
	}
}
