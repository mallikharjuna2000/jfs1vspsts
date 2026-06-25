package com.codegnan.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
	private Integer userId;
	@Size(min = 3, max = 20, message = "First Name Must be between 3 to 20 characters")
	private String fname;
	@NotNull(message = "LastName cannot be null")
	private String lname;
	@Email(message = "Invalid Email Format")
	private String emailAddress;
	@Size(min = 10, max = 10, message = "Phoen number Must be 10 digits")
	private String phone;
}
