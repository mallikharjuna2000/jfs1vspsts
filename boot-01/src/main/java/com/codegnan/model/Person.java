package com.codegnan.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Component
public class Person {
	@Value("101")
	private int id;
	@Value("malli")
	private String name;
	@Value("malli@codegnan")
	private String email;
	@Autowired
	private Address address;
}
