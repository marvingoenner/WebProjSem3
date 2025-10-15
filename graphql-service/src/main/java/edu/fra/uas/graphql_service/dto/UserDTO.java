package edu.fra.uas.graphql_service.dto;

import java.util.List;

public class UserDTO {
    private Long id; // ID of the user
    private String username; // Username of the user
    private String password; // Password of the user -> not in graphql scheme only for mapping object
    private List<Integer> recipes; // List of recipe IDs associated with the user

    // Getter and Setter for ID
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // Getter and Setter for Username
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    // Getter and Setter for Password
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // Getter and Setter for Recipes
    public List<Integer> getRecipes() { return recipes; }
    public void setRecipes(List<Integer> recipes) { this.recipes = recipes; }
}
