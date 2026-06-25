package com.codegnan.controller;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.codegnan.model.User;
import com.codegnan.service.UserService;

@Controller
public class UserGraphQLController {

    private final UserService userService;

    public UserGraphQLController(
            UserService userService) {

        this.userService = userService;
    }

    @QueryMapping
    public List<User> findAllUsers() {

        return userService.findAllUsers();
    }

    @QueryMapping
    public User findUserById(
            @Argument Integer userId) {

        return userService.findByUserId(userId);
    }

    @MutationMapping
    public User addUser(

            @Argument String firstName,
            @Argument String lastName,
            @Argument String email,
            @Argument String mobile) {

        User user = new User(
                firstName,
                lastName,
                email,
                mobile);

        return userService.addUser(user);
    }

    @MutationMapping
    public User updateUser(

            @Argument Integer userId,
            @Argument String firstName,
            @Argument String lastName,
            @Argument String email,
            @Argument String mobile) {

        User user = new User(
                firstName,
                lastName,
                email,
                mobile);

        return userService.updateUser(
                userId,
                user);
    }

    @MutationMapping
    public String deleteUser(
            @Argument Integer userId) {

        userService.deleteUser(userId);

        return "User Deleted Successfully";
    }
}