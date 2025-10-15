package edu.fra.uas.recipe_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import edu.fra.uas.recipe_service.model.Ingredient;
import edu.fra.uas.recipe_service.model.Recipe;
import edu.fra.uas.recipe_service.repository.IngredientRepository;
import edu.fra.uas.recipe_service.repository.RecipeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


@Service
public class RecipeService {

    // Logger to log information
    private static final Logger log = LoggerFactory.getLogger(RecipeService.class);

    // Autowired repositories for Recipes and Ingredients
    @Autowired
    private RecipeRepository recipeRepository;

    @Autowired
    private IngredientRepository ingredientRepository;

    // ------- Recipes -------
    
    // Retrieves all recipes
    public List<Recipe> getAllRecipes() {
        log.debug("Retrieving all recipes");
        return recipeRepository.findAll();
    }

    // Retrieves a recipe by its ID
    public Recipe getRecipeById(Long id) {
        log.debug("Retrieving recipe with ID: " + id);
        return recipeRepository.findById(id).orElse(null);
    }

    // Creates a new recipe and calculates its nutritional values
    public ResponseEntity<?> createRecipe(Recipe recipe) {
    log.debug("Creating a new recipe...");

    // Error: Recipe name is missing
    if (recipe.getName() == null || recipe.getName().trim().isEmpty()) {
        log.error("Recipe creation failed: Name is required.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Recipe name is required."));
    }

    //  Error: No ingredients provided
    if (recipe.getIngredients() == null || recipe.getIngredients().isEmpty()) {
        log.error("Recipe creation failed: At least one ingredient is required.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "At least one ingredient is required."));
    }

    // Load full ingredient details & check if they exist
    List<Ingredient> validIngredients = new ArrayList<>();
    List<Long> missingIngredients = new ArrayList<>();

    for (Ingredient ingredient : recipe.getIngredients()) {
        if (ingredient.getId() == null) {
            log.error("Ingredient ID is missing.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "Ingredient ID is required."));
        }

        Ingredient fullIngredient = ingredientRepository.findById(ingredient.getId()).orElse(null);
        if (fullIngredient != null) {
            validIngredients.add(fullIngredient);
        } else {
            missingIngredients.add(ingredient.getId());
        }
    }

    // Error: Some ingredients are missing
    if (!missingIngredients.isEmpty()) {
        log.error("Recipe creation failed: Ingredients not found: " + missingIngredients);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error", "Some ingredients were not found", "missing_ingredients", missingIngredients));
    }

    //  Set the valid ingredients
    recipe.setIngredients(validIngredients);

    //  Recalculate nutrition values
    recipe.calculateNutrition();

    //  Save and return the recipe
    Recipe savedRecipe = recipeRepository.save(recipe);
    log.info("Recipe '{}' created successfully with ID {}", savedRecipe.getName(), savedRecipe.getId());

    return ResponseEntity.status(HttpStatus.CREATED).body(savedRecipe);
    }

    // Updates an existing recipe
    // Updates an existing recipe by adding a new ingredient while keeping the existing ones
public Recipe updateRecipe(Long id, Recipe updatedRecipe) {
    log.debug("Updating recipe with ID: " + id);

    // Find the existing recipe
    Recipe existingRecipe = recipeRepository.findById(id).orElse(null);
    if (existingRecipe == null) {
        return null; // Return null if the recipe does not exist (404 Not Found)
    }

    // Keep the existing ingredients and add the new ones
    List<Ingredient> updatedIngredients = new ArrayList<>(existingRecipe.getIngredients());

    for (Ingredient ingredient : updatedRecipe.getIngredients()) {
        // Check if the ingredient is already in the recipe
        if (updatedIngredients.stream().noneMatch(i -> i.getId().equals(ingredient.getId()))) {
            // Load full ingredient details from the repository
            Ingredient fullIngredient = ingredientRepository.findById(ingredient.getId()).orElse(null);
            if (fullIngredient != null) {
                updatedIngredients.add(fullIngredient);
            } else {
                log.warn("Ingredient with ID " + ingredient.getId() + " not found, skipping it.");
            }
        }
    }

    // Update only the necessary fields
    existingRecipe.setName(updatedRecipe.getName());
    existingRecipe.setDescription(updatedRecipe.getDescription());
    existingRecipe.setIngredients(updatedIngredients); // Set updated ingredients list

    // Recalculate nutritional values based on new ingredients
    existingRecipe.calculateNutrition();

    // Save and return the updated recipe
    return recipeRepository.update(id, existingRecipe);
}


    // Deletes a recipe by its ID
    public ResponseEntity<String> deleteRecipe(Long id) {
    log.debug("Deleting recipe with ID: " + id);
    
    // Check if the recipe with the given ID exists
    if (recipeRepository.findById(id).isPresent()) {
        recipeRepository.delete(id); // Deletes the recipe with the given ID
        // Successful deletion: Return HTTP status 204 NoContent
        return ResponseEntity.noContent().build();
    }
    
    // If the recipe is not found, return HTTP status 404 (Not Found) and an error message
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recipe with ID " + id + " not found.");

    }

    // Retrieves ingredients for a specific recipe
    public List<Ingredient> getIngredientsByRecipe(Long recipeId) {
        log.debug("Retrieving ingredients for recipe with ID: " + recipeId);
        Recipe recipe = recipeRepository.findById(recipeId).orElse(null);
        return recipe != null ? recipe.getIngredients() : null;
    }

    // ------- Ingredients -------

    // Retrieves all ingredients
    public List<Ingredient> getAllIngredients() {
        log.debug("Retrieving all ingredients");
        return ingredientRepository.findAll();
    }

    // Retrieves an ingredient by its ID
    public Ingredient getIngredientById(Long id) {
        log.debug("Retrieving ingredient with ID: " + id);
        return ingredientRepository.findById(id).orElse(null);
    }


    // Creates a new ingredient
    public Ingredient createIngredient(Ingredient ingredient) {
        log.debug("Creating a new ingredient: " + ingredient.getName());
        return ingredientRepository.save(ingredient);
    }


    // Updates an existing ingredient
    public Ingredient updateIngredient(Long id, Ingredient updatedIngredient) {
        log.debug("Updating ingredient with ID: " + id);

    // Find existing ingredient
     Ingredient existingIngredient = ingredientRepository.findById(id).orElse(null);
        if (existingIngredient != null) {
        // Update fields without changing the ID
        existingIngredient.setName(updatedIngredient.getName());
        existingIngredient.setKcal(updatedIngredient.getKcal());
        existingIngredient.setFett(updatedIngredient.getFett());
        existingIngredient.setKohlenhydrate(updatedIngredient.getKohlenhydrate());
        existingIngredient.setZucker(updatedIngredient.getZucker());
        existingIngredient.setEiweiss(updatedIngredient.getEiweiss());
        existingIngredient.setSalz(updatedIngredient.getSalz());
        // Save the updated ingredient
        return ingredientRepository.update(id, existingIngredient);
    }
        // If the ingredient doesn't exist, throw an exception
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Ingredient with ID " + id + " not found.");
    }


    // Deletes an ingredient by its ID
     
     public ResponseEntity<String> deleteIngredient(Long id) {
        log.debug("Deleting ingredient with ID: " + id);
    
        // Check if the ingredient with the given ID exists
        if (ingredientRepository.findById(id).isPresent()) {
            ingredientRepository.delete(id); // Deletes the ingredient with the given ID
            // Return a success message with status 200 (OK)
            return ResponseEntity.noContent().build();
         }
    
        // If the ingredient is not found, return HTTP status 404 (Not Found) with an error message
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
    
    
    

    // ------- Adding and Removing Ingredients in Recipes -------

    // Adds an ingredient to a recipe
    public Recipe addIngredientToRecipe(Long recipeId, Long ingredientId) {
        log.debug("Adding ingredient with ID " + ingredientId + " to recipe with ID " + recipeId);
        Recipe recipe = recipeRepository.findById(recipeId).orElse(null);
        Ingredient ingredient = ingredientRepository.findById(ingredientId).orElse(null);

        if (recipe != null && ingredient != null) {
            recipe.getIngredients().add(ingredient); // Add the ingredient to the recipe
            recipe.calculateNutrition(); // Recalculate nutrition values
            return recipeRepository.update(recipeId, recipe); // Save the updated recipe
        }

        return null;
    }

    // Removes an ingredient from a recipe
    public Recipe removeIngredientFromRecipe(Long recipeId, Long ingredientId) {
        log.debug("Removing ingredient with ID " + ingredientId + " from recipe with ID " + recipeId);
        Recipe recipe = recipeRepository.findById(recipeId).orElse(null);

        if (recipe != null) {
            // Remove the ingredient from the recipe's ingredient list
            recipe.getIngredients().removeIf(ingredient -> ingredient.getId().equals(ingredientId));
            recipe.calculateNutrition(); // Recalculate nutrition after removal
            return recipeRepository.update(recipeId, recipe); // Save the updated recipe
        }

        return null;
    }

    // ------- Recipe Search Based on Criteria -------

    // Searches for recipes based on various criteria (e.g., nutritional values, ingredients, etc.)
    public List<Recipe> searchRecipes(
        String name,
        Double minKcal, Double maxKcal,
        Double minFett, Double maxFett,
        Double minKohlenhydrate, Double maxKohlenhydrate,
        Double maxZucker,
        Double minEiweiss, Double maxEiweiss,
        Double maxSalz,
        List<String> ingredients, boolean requireAllIngredients, 
        String descriptionContains) {

    log.debug("Searching recipes with criteria: Name=" + name + ", minKcal=" + minKcal + ", maxKcal=" + maxKcal +
            ", minFett=" + minFett + ", maxFett=" + maxFett +
            ", minKohlenhydrate=" + minKohlenhydrate + ", maxKohlenhydrate=" + maxKohlenhydrate +
            ", maxZucker=" + maxZucker + ", minEiweiss=" + minEiweiss + ", maxEiweiss=" + maxEiweiss +
            ", maxSalz=" + maxSalz + ", ingredients=" + ingredients + ", descriptionContains=" + descriptionContains);

    List<Recipe> allRecipes = recipeRepository.findAll();

    return allRecipes.stream()
            .filter(recipe -> {
                boolean matches = true;

                // Filter by recipe name
                if (name != null && !name.trim().isEmpty()) {
                    matches = matches && recipe.getName().toLowerCase().contains(name.toLowerCase().trim());
                }

                // Filter by description
                if (descriptionContains != null && !descriptionContains.trim().isEmpty()) {
                    matches = matches && recipe.getDescription().toLowerCase().contains(descriptionContains.toLowerCase().trim());
                }

                // Filter by nutritional values
                if (minKcal != null) matches = matches && recipe.getKcal() >= minKcal;
                if (maxKcal != null) matches = matches && recipe.getKcal() <= maxKcal;
                if (minFett != null) matches = matches && recipe.getFett() >= minFett;
                if (maxFett != null) matches = matches && recipe.getFett() <= maxFett;
                if (minKohlenhydrate != null) matches = matches && recipe.getKohlenhydrate() >= minKohlenhydrate;
                if (maxKohlenhydrate != null) matches = matches && recipe.getKohlenhydrate() <= maxKohlenhydrate;
                if (maxZucker != null) matches = matches && recipe.getZucker() <= maxZucker;
                if (minEiweiss != null) matches = matches && recipe.getEiweiss() >= minEiweiss;
                if (maxEiweiss != null) matches = matches && recipe.getEiweiss() <= maxEiweiss;
                if (maxSalz != null) matches = matches && recipe.getSalz() <= maxSalz;

                // 🔍 **Multi-Ingredient Search (AND / OR)**
                if (ingredients != null && !ingredients.isEmpty()) {
                    List<String> recipeIngredientNames = recipe.getIngredients().stream()
                            .map(ing -> ing.getName().toLowerCase().trim())
                            .toList();

                    if (requireAllIngredients) {
                        // AND-Logik: Rezept needs all ingredients
                        matches = matches && ingredients.stream()
                                .map(String::toLowerCase)
                                .allMatch(recipeIngredientNames::contains);
                    } else {
                        // OR-Logik: Rezept needs one or more ingredients
                        matches = matches && ingredients.stream()
                                .map(String::toLowerCase)
                                .anyMatch(recipeIngredientNames::contains);
                    }
                }

                return matches;
            })
            .toList();
        }

}
