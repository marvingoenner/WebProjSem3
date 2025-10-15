package edu.fra.uas.recipe_service.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a recipe with nutritional values and ingredients.
 * Each recipe has a unique ID and contains a list of ingredients.
 */
public class Recipe {
    
    // Static counter to auto-increment IDs for each new recipe instance
    private static Long idCounter = 1L;

    // Attributes of the recipe
    private Long id;                  
    private String name;               
    private String description;        
    private double kcal;               
    private double fett;               
    private double kohlenhydrate;     
    private double zucker;             
    private double eiweiss;           
    private double salz;               
    private List<Ingredient> ingredients = new ArrayList<>(); // List of ingredients in the recipe

    /**
     * Default constructor that assigns a unique ID to each new recipe.
     */
    public Recipe() {
        this.id = idCounter++;  // Assigns the current counter value and increments it
    }

    // Getter and Setter methods for accessing and modifying the recipe's properties

    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<Ingredient> getIngredients() { return ingredients; }

    /**
     * Sets the list of ingredients for the recipe and recalculates the nutritional values.
     * @param ingredients The list of ingredients.
     */
    public void setIngredients(List<Ingredient> ingredients) { 
        this.ingredients = ingredients;
        calculateNutrition(); // Update nutrition values based on the new ingredients
    }

    /**
     * Calculates the total nutritional values based on the ingredients.
     * Loops through all ingredients and sums up their nutritional values.
     */
    public void calculateNutrition() {
        this.kcal = 0;
        this.fett = 0;
        this.kohlenhydrate = 0;
        this.zucker = 0;
        this.eiweiss = 0;
        this.salz = 0;

        for (Ingredient ingredient : ingredients) {
            this.kcal += ingredient.getKcal();
            this.fett += ingredient.getFett();
            this.kohlenhydrate += ingredient.getKohlenhydrate();
            this.zucker += ingredient.getZucker();
            this.eiweiss += ingredient.getEiweiss();
            this.salz += ingredient.getSalz();
        }
    }

    // Getters for calculated nutritional values
    public double getKcal() { return kcal; }
    public double getFett() { return fett; }
    public double getKohlenhydrate() { return kohlenhydrate; }
    public double getZucker() { return zucker; }
    public double getEiweiss() { return eiweiss; }
    public double getSalz() { return salz; }
}
