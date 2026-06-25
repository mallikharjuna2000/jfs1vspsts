package com.codegnan.service;

import java.util.List;

import com.codegnan.model.User;

public interface UserService {

    User addUser(User user);

    User findByUserId(Integer userId);

    void deleteUser(Integer userId);

    User updateUser(Integer userId, User user);

    List<User> findAllUsers();
}