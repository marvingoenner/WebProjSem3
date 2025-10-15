package edu.fra.uas.user_service.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import edu.fra.uas.user_service.model.User;
import edu.fra.uas.user_service.service.UserService;

import java.util.ArrayList;
import java.util.Arrays;

@Component
public class InitConfig {

    @Autowired
    private UserService userService;

// Creating default users in the system
    @PostConstruct
 public void init() {
    userService.createUser(new User(null, "admin", "password", new ArrayList<>(Arrays.asList())));
    userService.createUser(new User(null, "user1", "password1", new ArrayList<>(Arrays.asList())));
    userService.createUser(new User(null, "user2", "password2", new ArrayList<>(Arrays.asList())));
    }

}



