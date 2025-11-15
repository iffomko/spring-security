package com.iffomko.springsecurity.utils;

import com.iffomko.springsecurity.models.Role;
import com.iffomko.springsecurity.models.User;
import com.iffomko.springsecurity.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) {
        userService.createAdminUser("admin", "admin");

        if (userService.getUserByUsername("user") == null) {
            userService.addUser(new User("user", "password",
                    Collections.singleton(Role.USER)));
        }
    }
}
