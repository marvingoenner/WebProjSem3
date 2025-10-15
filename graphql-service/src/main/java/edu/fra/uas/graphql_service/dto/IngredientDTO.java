package edu.fra.uas.graphql_service.dto;

public class IngredientDTO {
    private Long id; // ID of the ingredient
    private String name; // Name of the ingredient
    private double kcal; // Calories of the ingredient
    private double fett; // Fat content of the ingredient
    private double kohlenhydrate; // Carbohydrates content of the ingredient
    private double zucker; // Sugar content of the ingredient
    private double eiweiss; // Protein content of the ingredient
    private double salz; // Salt content of the ingredient

    // Getter and Setter for ID
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // Getter and Setter for Name
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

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
}
