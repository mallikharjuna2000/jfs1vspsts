package com.codegnan.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.codegnan.dto.UserDto;
import com.codegnan.exceptions.RecordAlreadyExistsException;
import com.codegnan.exceptions.UserNotFoundException;
import com.codegnan.mapper.UserMapper;
import com.codegnan.model.User;
import com.codegnan.repository.UserRepository;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {
	private UserRepository userRepository;
	private UserMapper userMapper;
	private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

	@Override
	public UserDto saveUser(UserDto userDto) {
		log.info("Saving user with email :{} ", userDto.getEmailAddress());
		Optional<User> existingUser = userRepository.findByEmail(userDto.getEmailAddress());
		if (existingUser.isPresent()) {
			throw new RecordAlreadyExistsException("User with email already exists " + userDto.getEmailAddress());
		}
		User user = userMapper.toEntity(userDto);
		User savedUser = userRepository.save(user);
		return userMapper.toDto(savedUser);
	}

	@Override
	public UserDto findByUserId(Integer userId) {
		log.info("Fetching user by id{} ", userId);
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User Not found in db " + userId));
		return userMapper.toDto(user);
	}

	@Override
	public List<UserDto> findAllUsers() {
		log.info("Fetching all users");
		return userRepository.findAll().stream().map(userMapper::toDto).collect(Collectors.toList());
	}

	@Override
	public UserDto updateUser(Integer userId, UserDto userDto) {
		log.info("Uopdate user id{}  ", userId);
		User existingUser = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User Not found in db " + userId));
		existingUser.setFirstName(userDto.getFname());
		existingUser.setLastName(userDto.getLname());
		existingUser.setEmail(userDto.getEmailAddress());
		existingUser.setPhone(userDto.getPhone());
		User updatedUser = userRepository.save(existingUser);
		return userMapper.toDto(updatedUser);
	}

	@Override
	public UserDto patchUser(Integer userId, UserDto userDto) {
	    log.info("Patching user with id {}", userId);

	    User existingUser = userRepository.findById(userId)
	            .orElseThrow(() ->
	                    new UserNotFoundException("User Not Found In Db " + userId));

	    // Only update non-null fields
	    if (userDto.getFname() != null) {
	        existingUser.setFirstName(userDto.getFname());
	    }

	    if (userDto.getLname() != null) {
	        existingUser.setLastName(userDto.getLname());
	    }

	    if (userDto.getEmailAddress() != null) {
	        // Optional: check duplicate email
	        userRepository.findByEmail(userDto.getEmailAddress())
	                .ifPresent(user -> {
	                    if (!user.getUserId().equals(userId)) {
	                        throw new RecordAlreadyExistsException(
	                                "Email already exists: " + userDto.getEmailAddress());
	                    }
	                });
	        existingUser.setEmail(userDto.getEmailAddress());
	    }

	    if (userDto.getPhone() != null) {
	        existingUser.setPhone(userDto.getPhone());
	    }

	    User updatedUser = userRepository.save(existingUser);
	    return userMapper.toDto(updatedUser);
	}
	@Override
	public void deleteByUserId(Integer userId) {
		log.warn("Deleting user with id{} ", userId);
		User existingUser = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User Not found in db " + userId));
		userRepository.deleteById(userId);
	}

	@Override
	public List<UserDto> saveAllUsers(List<UserDto> userDtos) {
		log.info("Saving{} users in bulk{} ", userDtos.size());
		for (UserDto dto : userDtos) {
			Optional<User> existingUser = userRepository.findByEmail(dto.getEmailAddress());
			if (existingUser.isPresent()) {
				throw new RecordAlreadyExistsException("User with email already exists " + dto.getEmailAddress());
			}
		}
		List<User> users = userDtos.stream().map(userMapper::toEntity).collect(Collectors.toList());

		List<User> savedUsers = userRepository.saveAll(users);
		return savedUsers.stream().map(userMapper::toDto).collect(Collectors.toList());
	}

}
