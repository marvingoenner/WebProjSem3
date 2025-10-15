package edu.fra.uas.graphql_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;

import edu.fra.uas.graphql_service.dto.RecipeDTO;
import edu.fra.uas.graphql_service.service.RecipeService;

import java.util.List;

@Controller
public class RecipeGraphQLController {

    @Autowired
    private RecipeService recipeService;

    /**
     * GraphQL query to get all recipes.
     * 
     * @return a list of all RecipeDTO objects
     */
    @QueryMapping
    public List<RecipeDTO> allRecipes() {
        return recipeService.getAllRecipes();
    }

    /**
     * GraphQL query to get a recipe by its ID.
     * 
     * @param id the ID of the recipe
     * @return the RecipeDTO object associated with the given ID
     */
    @QueryMapping
    public RecipeDTO getRecipe(@Argument Long id) {
        return recipeService.getRecipeById(id);
    }


    /**
     * GraphQL query to search for recipes based on various criteria.
     * 
     * @param name the name of the recipe
     * @param minKcal the minimum calories
     * @param maxKcal the maximum calories
     * @param minFett the minimum fat
     * @param maxFett the maximum fat
     * @param minKohlenhydrate the minimum carbohydrates
     * @param maxKohlenhydrate the maximum carbohydrates
     * @param minZucker the minimum sugar
     * @param maxZucker the maximum sugar
     * @param minEiweiss the minimum protein
     * @param maxEiweiss the maximum protein
     * @param maxSalz the maximum salt
     * @param ingredient an ingredient to search for
     * @param descriptionContains a string that should be contained in the description
     * @return a list of RecipeDTO objects matching the search criteria
     */
    @QueryMapping
    public List<RecipeDTO> searchRecipes(
            @Argument String name,
            @Argument Double minKcal,
            @Argument Double maxKcal,
            @Argument Double minFett,
            @Argument Double maxFett,
            @Argument Double minKohlenhydrate,
            @Argument Double maxKohlenhydrate,
            @Argument Double minZucker,
            @Argument Double maxZucker,
            @Argument Double minEiweiss,
            @Argument Double maxEiweiss,
            @Argument Double maxSalz,
            @Argument String ingredient,
            @Argument String descriptionContains) {

        return recipeService.searchRecipes(
                name, minKcal, maxKcal, minFett, maxFett,
                minKohlenhydrate, maxKohlenhydrate, minZucker, maxZucker,
                minEiweiss, maxEiweiss, maxSalz, ingredient, descriptionContains);
    }
}

