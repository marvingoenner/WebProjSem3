package edu.fra.uas.recipe_service.repository;

import org.springframework.stereotype.Repository;
import edu.fra.uas.recipe_service.model.Ingredient;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

/**
 * Repository class for managing ingredients in an in-memory storage.
 * This class provides basic CRUD operations (Create, Read, Update, Delete) 
 * for handling ingredient data.
 */
@Repository
public class IngredientRepository {

    // HashMap to store ingredients in memory, using the ingredient ID as the key
    private final HashMap<Long, Ingredient> ingredients = new HashMap<>();

    /**
     * Retrieves all stored ingredients.
     * @return A list containing all ingredients.
     */
    public List<Ingredient> findAll() {
        return new ArrayList<>(ingredients.values()); // Converts HashMap values to a List
    }

    /**
     * Finds an ingredient by its ID.
     * @param id The ID of the ingredient to search for.
     * @return An Optional containing the ingredient if found, otherwise an empty Optional.
     */
    public Optional<Ingredient> findById(Long id) {
        return Optional.ofNullable(ingredients.get(id)); // Wraps the ingredient in an Optional to handle null cases
    }

    /**
     * Saves a new ingredient in the repository.
     * If an ingredient with the same ID already exists, it will be replaced.
     * @param ingredient The ingredient object to be saved.
     * @return The saved ingredient.
     */
    public Ingredient save(Ingredient ingredient) {
        ingredients.put(ingredient.getId(), ingredient); // Store the ingredient using its ID as the key
        return ingredient;
    }

    /**
     * Updates an existing ingredient in the repository.
     * This method replaces the ingredient with the given ID.
     * @param id The ID of the ingredient to update.
     * @param updatedIngredient The new ingredient object with updated values.
     * @return The updated ingredient.
     */
    public Ingredient update(Long id, Ingredient updatedIngredient) {
        ingredients.put(id, updatedIngredient); // Ensure the ID remains the same
        return updatedIngredient;
    }
    

    /**
     * Deletes an ingredient from the repository by its ID.
     * @param id The ID of the ingredient to be removed.
     */
    public void delete(Long id) {
        ingredients.remove(id); // Removes the ingredient from the HashMap
    }
}
