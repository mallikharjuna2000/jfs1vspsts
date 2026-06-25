package com.codegnan.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Component
public class Address {
	@Value("Hyderabd")
	private String city;
	@Value("Telangana")
	private String name;
}
