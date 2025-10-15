package edu.fra.uas.recipe_service.controller;

import edu.fra.uas.recipe_service.model.Ingredient;
import edu.fra.uas.recipe_service.model.Recipe;
import edu.fra.uas.recipe_service.service.RecipeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController // Indicates this class is a REST controller
@RequestMapping("/api") // Base path for all endpoints in this controller
public class RecipeController {

    @Autowired
    private RecipeService recipeService; // Injecting the RecipeService to handle business logic

//recipes

    // Endpoint to get a list of all recipes
    @GetMapping("/recipes")
    public ResponseEntity<List<Recipe>> getAllRecipes() {
        List<Recipe> recipes = recipeService.getAllRecipes();
        if (recipes.isEmpty()) {
            return ResponseEntity.noContent().build(); // Returns 204 if no recipes are found
        }
        return ResponseEntity.ok(recipes); // Returns 200 with the list of recipes
    }

    // Endpoint to get a specific recipe by its ID
    @GetMapping("/recipes/{id}")
    public ResponseEntity<Recipe> getRecipeById(@PathVariable Long id) {
        Recipe recipe = recipeService.getRecipeById(id);
        if (recipe == null) {
            return ResponseEntity.notFound().build(); // Returns 404 if the recipe is not found
        }
        return ResponseEntity.ok(recipe); // Returns 200 with the recipe details
    }

   // Endpoint to create a new recipe
    @PostMapping("/recipes")
    public ResponseEntity<?> createRecipe(@RequestBody Recipe recipe) {
    // Überprüft, ob der Name leer ist
    if (recipe.getName() == null || recipe.getName().trim().isEmpty()) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build(); // 400 Bad Request ohne Body
    }
    // Überprüft, ob Zutaten vorhanden sind
    if (recipe.getIngredients() == null || recipe.getIngredients().isEmpty()) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build(); // 400 Bad Request ohne Body
    }
    // Rezept an den Service weiterleiten und speichern
    return recipeService.createRecipe(recipe);
    }   


    // Endpoint to update an existing recipe by its ID
    @PutMapping("/recipes/{id}")
public ResponseEntity<?> updateRecipe(@PathVariable Long id, @RequestBody Recipe updatedRecipe) {
    Recipe recipe = recipeService.updateRecipe(id, updatedRecipe);

    if (recipe == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        
    }
    return ResponseEntity.ok(recipe); // Returns 200 OK with updated recipe
}

    // Endpoint to delete a recipe by its ID
    @DeleteMapping("/recipes/{id}")
    public ResponseEntity<String> deleteRecipe(@PathVariable Long id) {
        // Call the service to delete the recipe and get the response
        ResponseEntity<String> response = recipeService.deleteRecipe(id);
        // Return the response from the service method
        return response;
    }

    //ingredients

    // Endpoint to get a list of all ingredients
    @GetMapping("/ingredients")
    public ResponseEntity<List<Ingredient>> getAllIngredients() {
        List<Ingredient> ingredients = recipeService.getAllIngredients();
        if (ingredients.isEmpty()) {
            return ResponseEntity.noContent().build(); // Returns 204 if no ingredients are found
        }
        return ResponseEntity.ok(ingredients); // Returns 200 with the list of ingredients
    }

    // Endpoint to get a specific ingredient by its ID
    @GetMapping("/ingredients/{id}")
    public ResponseEntity<Ingredient> getIngredientById(@PathVariable Long id) {
        Ingredient ingredient = recipeService.getIngredientById(id);
        if (ingredient == null) {
            return ResponseEntity.notFound().build(); // Returns 404 if the ingredient is not found
        }
        return ResponseEntity.ok(ingredient); // Returns 200 with the ingredient details
    }

    @PostMapping("/ingredients")
    public ResponseEntity<?> createIngredient(@RequestBody Ingredient ingredient) {
        // Überprüfen, ob der Name fehlt oder leer ist
        if (ingredient.getName() == null || ingredient.getName().trim().isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build(); // 400 Bad Request ohne Body
        }
    
        // Zutat erstellen
        Ingredient createdIngredient = recipeService.createIngredient(ingredient);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdIngredient); // 201 Created
    }

    

    // Endpoint to update an existing ingredient by its ID
    @PutMapping("/ingredients/{id}")
    public ResponseEntity<?> updateIngredient(@PathVariable Long id, @RequestBody Ingredient updatedIngredient) {

    // Try to update the ingredient
    Ingredient ingredient = recipeService.updateIngredient(id, updatedIngredient);
    if (ingredient == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // Returns 404 Not Found with no body
    }

    return ResponseEntity.ok(ingredient); // Returns 200 OK with the updated ingredient
    }

    // Endpoint to delete an ingredient by its ID
    @DeleteMapping("/ingredients/{id}")
    public ResponseEntity<String> deleteIngredient(@PathVariable Long id) {
        // Call the service to delete the ingredient and get the response
        ResponseEntity<String> response = recipeService.deleteIngredient(id);
        // Return the response from the service method
        return response;
    }


    // Endpoint to search for recipes based on multiple optional criteria
    
    @GetMapping("/recipes/search")
    public ResponseEntity<List<Recipe>> searchRecipes(
        @RequestParam(required = false) String name, // Optional: Search by recipe name
        @RequestParam(required = false) Double minKcal, 
        @RequestParam(required = false) Double maxKcal, 
        @RequestParam(required = false) Double minFett, 
        @RequestParam(required = false) Double maxFett,
        @RequestParam(required = false) Double minKohlenhydrate, 
        @RequestParam(required = false) Double maxKohlenhydrate, 
        @RequestParam(required = false) Double maxZucker, 
        @RequestParam(required = false) Double minEiweiss, 
        @RequestParam(required = false) Double maxEiweiss, 
        @RequestParam(required = false) Double maxSalz, 
        @RequestParam(required = false) String ingredients, // Now supports multiple ingredients (comma-separated)
        @RequestParam(required = false, defaultValue = "false") boolean requireAllIngredients, // Require all ingredients?
        @RequestParam(required = false) String descriptionContains) { // Optional: Search in description

    // Convert the `ingredients` query parameter into a list (if provided)
    List<String> ingredientList = (ingredients != null && !ingredients.isEmpty())
            ? Arrays.stream(ingredients.split(","))
                    .map(String::trim)  // Remove spaces around ingredient names
                    .map(String::toLowerCase) // Convert to lowercase for case-insensitive matching
                    .toList()
            : new ArrayList<>();

    // Call the service method to perform the search
    List<Recipe> recipes = recipeService.searchRecipes(
            name, minKcal, maxKcal, minFett, maxFett, minKohlenhydrate, maxKohlenhydrate, maxZucker,
            minEiweiss, maxEiweiss, maxSalz, ingredientList, requireAllIngredients, descriptionContains);

     // If no matching recipes found, return HTTP 204 No Content
     if (recipes.isEmpty()) {
           return ResponseEntity.noContent().build();
        }

        // Return HTTP 200 OK with the list of matching recipes
        return ResponseEntity.ok(recipes);
    }





}
