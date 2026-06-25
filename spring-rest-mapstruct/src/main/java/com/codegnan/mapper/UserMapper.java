package com.codegnan.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.codegnan.dto.UserDto;
import com.codegnan.model.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
	@Mapping(source = "firstName", target = "fname")
	@Mapping(source = "lastName", target = "lname")
	@Mapping(source = "email", target = "emailAddress")
	@Mapping(source = "mobile", target = "phone")
	UserDto toDto(User user);

	@Mapping(source = "fname", target = "firstName")
	@Mapping(source = "lname", target = "lastName")
	@Mapping(source = "emailAddress", target = "email")
	@Mapping(source = "phone", target = "mobile")
	User toEntity(UserDto userDto);
}
