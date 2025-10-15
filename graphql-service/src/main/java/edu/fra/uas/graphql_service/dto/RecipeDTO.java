package edu.fra.uas.graphql_service.dto;

import java.util.List;

public class RecipeDTO {
    private Long id; // ID of the recipe
    private String name; // Name of the recipe
    private String description; // Description of the recipe
    private double kcal; // Calories of the recipe
    private double fett; // Fat content of the recipe
    private double kohlenhydrate; // Carbohydrates content of the recipe
    private double zucker; // Sugar content of the recipe
    private double eiweiss; // Protein content of the recipe
    private double salz; // Salt content of the recipe
    private List<IngredientDTO> ingredients; // List of ingredients in the recipe

    // Getter and Setter for ID
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // Getter and Setter for Name
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // Getter and Setter for Description
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    // Getter and Setter for Calories
    public double getKcal() { return kcal; }
    public void setKcal(double kcal) { this.kcal = kcal; }

    // Getter and Setter for Fat
    public double getFett() { return fett; }
    public void setFett(double fett) { this.fett = fett; }

    // Getter and Setter for Carbohydrates
    public double getKohlenhydrate() { return kohlenhydrate; }
    public void setKohlenhydrate(double kohlenhydrate) { this.kohlenhydrate = kohlenhydrate; }

    // Getter and Setter for Sugar
    public double getZucker() { return zucker; }
    public void setZucker(double zucker) { this.zucker = zucker; }

    // Getter and Setter for Protein
    public double getEiweiss() { return eiweiss; }
    public void setEiweiss(double eiweiss) { this.eiweiss = eiweiss; }

    // Getter and Setter for Salt
    public double getSalz() { return salz; }
    public void setSalz(double salz) { this.salz = salz; }

    // Getter and Setter for Ingredients
    public List<IngredientDTO> getIngredients() { return ingredients; }
    public void setIngredients(List<IngredientDTO> ingredients) { this.ingredients = ingredients; }
}