package edu.fra.uas.graphql_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import edu.fra.uas.graphql_service.dto.UserDTO;
import edu.fra.uas.graphql_service.service.UserService;

import java.util.List;

@Controller
public class UserGraphQLController {

    @Autowired
    private UserService userService;

    /**
     * GraphQL query to get all users.
     * 
     * @return a list of all UserDTO objects
     */
    @QueryMapping
    public List<UserDTO> allUsers() {
        return userService.getAllUsers();
    }

    /**
     * GraphQL query to get a user by their ID.
     * 
     * @param id the ID of the user
     * @return the UserDTO object associated with the given ID
     */
    @QueryMapping
    public UserDTO getUserById(@Argument Long id) {
        return userService.getUserById(id);
    }
}
