package edu.fra.uas.graphql_service.dto;

import java.util.List;

public class UserWithRecipes {
    private UserDTO user; // User details
    private List<RecipeDTO> recipes; // List of recipes associated with the user

    // Constructor to initialize UserWithRecipes
    public UserWithRecipes(UserDTO user, List<RecipeDTO> recipes) {
        this.user = user;
        this.recipes = recipes;
    }

    // Getter for user
    public UserDTO getUser() {
        return user;
    }

    // Getter for recipes
    public List<RecipeDTO> getRecipes() {
        return recipes;
    }
}

