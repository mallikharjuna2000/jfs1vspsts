package com.codegnan;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.codegnan.model.User;
import com.codegnan.service.UserService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@SpringBootApplication
// commandline runner is an interface provided by springboot that allows you to execute code
//automatically after the application starts.
public class BootdatajpaApplication implements CommandLineRunner {

	private UserService userService;

	public static void main(String[] args) {
		SpringApplication.run(BootdatajpaApplication.class, args);
	}

	public void run(String... args) throws Exception {
		User user1 = new User("malli", "arjun", "malli@codegnan", "9182454984");
		User user2 = new User("mahesh", "babu", "mahesh@codegnan", "9988454984");
		User user3 = new User("mani", "sharma", "mani@codegnan", "9182454433");
		userService.addUser(user1);
		userService.addUser(user2);
		userService.addUser(user3);
		System.out.println("User Objects are saved succesfully");

		System.out.println("Find All Users");
		List<User> users = userService.findAllUsers();
		users.forEach(System.out::println);
		
		System.out.println("Find By User Id : 2");
		User fetchUser=userService.findByUserId(2);
		System.out.println("Found user "+fetchUser);
		User updateUser=new User();
		updateUser.setFirstName("mani");
		updateUser.setLastName("kanta");
		updateUser.setEmail("kanta@codeegnan");
		updateUser.setPhone("8899983344");
		userService.updateUser(13, updateUser);
		
		System.out.println("Delete the record 1");
		userService.deleteUser(1);
	}
}
