package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.codegnan.dto.UserDto;
import com.codegnan.mapper.UserMapper;
import com.codegnan.model.User;
import com.codegnan.repository.UserRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {
	private static Logger log = LoggerFactory.getLogger(UserServiceImpl.class);
	private UserRepository userRepository;
	private UserMapper userMapper;

	@Override
	public UserDto addUser(UserDto userDto) {
		log.info("UserController : UserServiceImpl{} ", userDto.getEmailAddress());
		// input data to entity
		User user = userMapper.toEntity(userDto);
		User dbUser = userRepository.save(user);
		UserDto result = userMapper.toDto(dbUser);
		return result;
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

}
