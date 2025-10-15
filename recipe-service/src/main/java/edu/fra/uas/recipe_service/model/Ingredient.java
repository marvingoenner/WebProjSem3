package edu.fra.uas.recipe_service.model;

/**
 * Represents an ingredient in the recipe system.
 * Each ingredient has nutritional values and an auto-incremented unique ID.
 */
public class Ingredient {
    
    // Static counter to auto-increment IDs for each new ingredient instance
    private static Long idCounter = 1L;

    // Attributes of the ingredient
    private Long id;                  
    private String name;              
    private double kcal;               
    private double fett;               
    private double kohlenhydrate;      
    private double zucker;            
    private double eiweiss;            
    private double salz;              

    
    //Default constructor that assigns a unique ID to each new ingredient.
    
    public Ingredient() {
        this.id = idCounter++;  // Assigns the current counter value and increments it
    }

    // Getter and Setter methods for accessing and modifying the ingredient's properties

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getKcal() { return kcal; }
    public void setKcal(double kcal) { this.kcal = kcal; }

    public double getFett() { return fett; }
    public void setFett(double fett) { this.fett = fett; }

    public double getKohlenhydrate() { return kohlenhydrate; }
    public void setKohlenhydrate(double kohlenhydrate) { this.kohlenhydrate = kohlenhydrate; }

    public double getZucker() { return zucker; }
    public void setZucker(double zucker) { this.zucker = zucker; }

    public double getEiweiss() { return eiweiss; }
    public void setEiweiss(double eiweiss) { this.eiweiss = eiweiss; }

    public double getSalz() { return salz; }
    public void setSalz(double salz) { this.salz = salz; }
}
