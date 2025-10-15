package edu.fra.uas.user_service.model;

import java.util.ArrayList;

public class User {
    private Long id;
    private String username;
    private String password;
    private ArrayList<Integer> recipes; // Favorite recipe list

    public User() {
        this.recipes = new ArrayList<>();
    }

    public User(Long id, String username, String password, ArrayList<Integer> recipes) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.recipes = (recipes != null) ? recipes : new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ArrayList<Integer> getRecipes() {
        return recipes;
    }

    public void setRecipes(ArrayList<Integer> recipes) {
        this.recipes = (recipes != null) ? recipes : new ArrayList<>();
    }

    public void addRecipe(int recipeId) {
        if (!recipes.contains(recipeId)) {
            recipes.add(recipeId);
        }
    }

    public boolean removeRecipe(int recipeId) {
        return recipes.remove(Integer.valueOf(recipeId));
    }
}