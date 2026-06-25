package com.codegnan.security;

import java.util.ArrayList;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * This class is used by Spring Security to load user details
 * during authentication.
 */
@Service
public class MyUserDetailsService implements UserDetailsService {

    /**
     * This method is called automatically by Spring Security
     * when a user tries to authenticate (login).
     *
     * @param username entered by the user
     * @return UserDetails object containing username, password, authorities
     */
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // Here we are returning a hard-coded user
        // username  : admin
        // password  : encrypted (BCrypt)
        // authorities: empty list (no roles)

        return new User(
                "admin",
                "$2a$12$WHQAt8wHWKGGgAIf7GAAqezo.EdU.BVbbtl2G1L9e0LQJNMB0KblG",
                new ArrayList<>()
        );
    }
}
