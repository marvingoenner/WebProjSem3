package edu.fra.uas.recipe_service.repository;

import org.springframework.stereotype.Repository;
import edu.fra.uas.recipe_service.model.Recipe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

/**
 * Repository class for managing recipes in an in-memory storage.
 * This class provides basic CRUD operations (Create, Read, Update, Delete) 
 * for handling recipe data.
 */
@Repository
public class RecipeRepository {

    // In-memory storage for recipes, using a HashMap where the key is the recipe ID
    private final HashMap<Long, Recipe> recipes = new HashMap<>();

    /**
     * Retrieves all stored recipes.
     * @return A list containing all recipes.
     */
    public List<Recipe> findAll() {
        return new ArrayList<>(recipes.values()); // Converts HashMap values to a List
    }

    /**
     * Finds a recipe by its ID.
     * @param id The ID of the recipe to search for.
     * @return An Optional containing the recipe if found, otherwise an empty Optional.
     */
    public Optional<Recipe> findById(Long id) {
        return Optional.ofNullable(recipes.get(id)); // Wraps the recipe in an Optional to handle null cases
    }

    /**
     * Saves a new recipe in the repository.
     * If a recipe with the same ID already exists, it will be replaced.
     * @param recipe The recipe object to be saved.
     * @return The saved recipe.
     */
    public Recipe save(Recipe recipe) {
        recipes.put(recipe.getId(), recipe); // Store the recipe using its ID as the key
        return recipe;
    }

    /**
     * Updates an existing recipe in the repository.
     * This method replaces the recipe with the given ID.
     * @param id The ID of the recipe to update.
     * @param updatedRecipe The new recipe object with updated values.
     * @return The updated recipe.
     */
    public Recipe update(Long id, Recipe updatedRecipe) {
        recipes.put(id, updatedRecipe); // Overwrites the existing recipe with the updated data
        return updatedRecipe;
    }

    /**
     * Deletes a recipe from the repository by its ID.
     * @param id The ID of the recipe to be removed.
     */
    public void delete(Long id) {
        recipes.remove(id); // Removes the recipe from the HashMap
    }
}
