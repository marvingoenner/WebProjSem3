package edu.fra.uas.recipe_service.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import edu.fra.uas.recipe_service.model.Ingredient;
import edu.fra.uas.recipe_service.model.Recipe;
import edu.fra.uas.recipe_service.service.RecipeService;

import java.util.Arrays;

@Component
public class InitConfig {

    // Injecting RecipeService to handle the creation of ingredients and recipes
    @Autowired
    private RecipeService recipeService;

    // This method runs automatically after the application starts to populate test data
    @PostConstruct
    public void loadData() {
        // Adding ingredients (Salt)
        Ingredient salt = new Ingredient();
        salt.setName("Salt");
        salt.setKcal(0); // Calories
        salt.setFett(0); // Fat
        salt.setKohlenhydrate(0); // Carbohydrates
        salt.setZucker(0); // Sugar
        salt.setEiweiss(0); // Protein
        salt.setSalz(1); // Salt
        recipeService.createIngredient(salt); // Save to the database

        // Adding ingredients (Sugar)
        Ingredient sugar = new Ingredient();
        sugar.setName("Sugar");
        sugar.setKcal(387);
        sugar.setFett(0);
        sugar.setKohlenhydrate(100);
        sugar.setZucker(100);
        sugar.setEiweiss(0);
        sugar.setSalz(0);
        recipeService.createIngredient(sugar);

        // Adding ingredients (Butter)
        Ingredient butter = new Ingredient();
        butter.setName("Butter");
        butter.setKcal(717);
        butter.setFett(81);
        butter.setKohlenhydrate(0.1);
        butter.setZucker(0.1);
        butter.setEiweiss(0.9);
        butter.setSalz(0);
        recipeService.createIngredient(butter);

        // Adding ingredients (Flour)
        Ingredient flour = new Ingredient();
        flour.setName("Flour");
        flour.setKcal(364);
        flour.setFett(1.0);
        flour.setKohlenhydrate(76.0);
        flour.setZucker(1.2);
        flour.setEiweiss(10.0);
        flour.setSalz(0.01);
        recipeService.createIngredient(flour);

        // Adding ingredients (Egg)
        Ingredient egg = new Ingredient();
        egg.setName("Egg");
        egg.setKcal(155);
        egg.setFett(11.0);
        egg.setKohlenhydrate(1.1);
        egg.setZucker(0.0);
        egg.setEiweiss(13.0);
        egg.setSalz(0.3);
        recipeService.createIngredient(egg);

        // Adding ingredients (Milk)
        Ingredient milk = new Ingredient();
        milk.setName("Milk");
        milk.setKcal(42);
        milk.setFett(1.0);
        milk.setKohlenhydrate(5.0);
        milk.setZucker(5.0);
        milk.setEiweiss(3.5);
        milk.setSalz(0.05);
        recipeService.createIngredient(milk);

        // Adding ingredients (Cheese)
        Ingredient cheese = new Ingredient();
        cheese.setName("Cheese");
        cheese.setKcal(402);
        cheese.setFett(33.0);
        cheese.setKohlenhydrate(1.3);
        cheese.setZucker(0.1);
        cheese.setEiweiss(25.0);
        cheese.setSalz(1.7);
        recipeService.createIngredient(cheese);

        // Adding ingredients (Tomato)
        Ingredient tomato = new Ingredient();
        tomato.setName("Tomato");
        tomato.setKcal(18);
        tomato.setFett(0.2);
        tomato.setKohlenhydrate(3.9);
        tomato.setZucker(2.6);
        tomato.setEiweiss(0.9);
        tomato.setSalz(0.03);
        recipeService.createIngredient(tomato);

        // Adding ingredients (Chicken)
        Ingredient chicken = new Ingredient();
        chicken.setName("Chicken");
        chicken.setKcal(165);
        chicken.setFett(3.6);
        chicken.setKohlenhydrate(0);
        chicken.setZucker(0);
        chicken.setEiweiss(31);
        chicken.setSalz(0.1);
        recipeService.createIngredient(chicken);

        // Adding ingredients (Cream)
        Ingredient cream = new Ingredient();
        cream.setName("Cream");
        cream.setKcal(200);
        cream.setFett(20.0);
        cream.setKohlenhydrate(2.0);
        cream.setZucker(1.0);
        cream.setEiweiss(2.0);
        cream.setSalz(0.1);
        recipeService.createIngredient(cream);

        // Adding ingredients (Spinach)
        Ingredient spinach = new Ingredient();
        spinach.setName("Spinach");
        spinach.setKcal(23);
        spinach.setFett(0.4);
        spinach.setKohlenhydrate(3.6);
        spinach.setZucker(0.4);
        spinach.setEiweiss(2.9);
        spinach.setSalz(0.1);
        recipeService.createIngredient(spinach);

        // Adding ingredients (Bell Pepper)
        Ingredient bellPepper = new Ingredient();
        bellPepper.setName("Bell Pepper");
        bellPepper.setKcal(31);
        bellPepper.setFett(0.3);
        bellPepper.setKohlenhydrate(6.0);
        bellPepper.setZucker(4.2);
        bellPepper.setEiweiss(1.0);
        bellPepper.setSalz(0.02);
        recipeService.createIngredient(bellPepper);

        // Adding ingredients (Ham)
        Ingredient ham = new Ingredient();
        ham.setName("Ham");
        ham.setKcal(145);
        ham.setFett(5.5);
        ham.setKohlenhydrate(1.5);
        ham.setZucker(0.3);
        ham.setEiweiss(21.0);
        ham.setSalz(1.3);
        recipeService.createIngredient(ham);

        // Adding ingredients (Tortilla)
        Ingredient tortilla = new Ingredient();
        tortilla.setName("tortilla");
        tortilla.setKcal(145);
        tortilla.setFett(5.5);
        tortilla.setKohlenhydrate(1.5);
        tortilla.setZucker(0.3);
        tortilla.setEiweiss(0.10);
        tortilla.setSalz(1.8);
        recipeService.createIngredient(tortilla);

        // Adding recipes (Pancake)
        Recipe pancake = new Recipe();
        pancake.setName("Pancake");
        pancake.setDescription("A classic pancake recipe, perfect for Breakfast.");
        pancake.setIngredients(Arrays.asList(flour, milk, egg, sugar, butter, salt)); // Adding ingredients to recipe
        pancake.calculateNutrition(); // Calculate total nutrition
        recipeService.createRecipe(pancake); // Save to database

        // Adding recipes (Waffle)
        Recipe waffle = new Recipe();
        waffle.setName("Waffle");
        waffle.setDescription("Delicious crispy waffles, great with syrup.");
        waffle.setIngredients(Arrays.asList(flour, milk, egg, sugar, butter, salt));
        waffle.calculateNutrition();
        recipeService.createRecipe(waffle);

        // Adding recipes (Scrambled Eggs)
        Recipe scrambledEggs = new Recipe();
        scrambledEggs.setName("Scrambled Eggs");
        scrambledEggs.setDescription("Fluffy scrambled eggs with a touch of salt.");
        scrambledEggs.setIngredients(Arrays.asList(egg, butter, salt, cheese, milk));
        scrambledEggs.calculateNutrition();
        recipeService.createRecipe(scrambledEggs);

        // Adding recipes (Omelette)
        Recipe omelette = new Recipe();
        omelette.setName("Omelette");
        omelette.setDescription("A classic egg omelette with cheese, breakfast.");
        omelette.setIngredients(Arrays.asList(egg, cheese, ham, spinach, butter, salt));
        omelette.calculateNutrition();
        recipeService.createRecipe(omelette);

        // Adding recipes (Grilled Cheese Sandwich)
        Recipe grilledCheese = new Recipe();
        grilledCheese.setName("Grilled Cheese Sandwich");
        grilledCheese.setDescription("Cheesy goodness between two crispy bread slices.");
        grilledCheese.setIngredients(Arrays.asList(flour, cheese, butter, tomato, spinach, salt));
        grilledCheese.calculateNutrition();
        recipeService.createRecipe(grilledCheese);

        // Adding recipes (Veggie Scramble)
        Recipe veggieScramble = new Recipe();
        veggieScramble.setName("Veggie Scramble");
        veggieScramble.setDescription("Scrambled eggs with a mix of fresh vegetables.");
        veggieScramble.setIngredients(Arrays.asList(egg, bellPepper, spinach, butter, salt, cheese));
        veggieScramble.calculateNutrition();
        recipeService.createRecipe(veggieScramble);

        // Adding recipes (Quesadilla)
        Recipe quesadilla = new Recipe();
        quesadilla.setName("Quesadilla");
        quesadilla.setDescription("Cheesy quesadilla with a crispy tortilla.");
        quesadilla.setIngredients(Arrays.asList(tortilla, cheese, bellPepper, chicken));
        quesadilla.calculateNutrition();
        recipeService.createRecipe(quesadilla);

        // Adding recipes (BBQ Chicken)
        Recipe bbqChicken = new Recipe();
        bbqChicken.setName("BBQ Chicken");
        bbqChicken.setDescription("Grilled chicken with tangy BBQ sauce.");
        bbqChicken.setIngredients(Arrays.asList(chicken, spinach, bellPepper));
        bbqChicken.calculateNutrition();
        recipeService.createRecipe(bbqChicken);

        // Output message indicating successful data load
        System.out.println("Test data has been successfully loaded!");
    }
}
