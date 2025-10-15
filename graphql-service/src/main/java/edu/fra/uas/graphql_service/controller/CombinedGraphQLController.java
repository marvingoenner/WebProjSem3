package edu.fra.uas.graphql_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import edu.fra.uas.graphql_service.dto.RecipeDTO;
import edu.fra.uas.graphql_service.dto.UserDTO;
import edu.fra.uas.graphql_service.dto.UserWithRecipes;
import edu.fra.uas.graphql_service.service.CombinedService;

import java.util.List;

@Controller
public class CombinedGraphQLController {

    @Autowired
    private CombinedService combinedService;

    @QueryMapping
    public List<UserDTO> getUsersWithSimilarRecipes(@Argument Long userId) {
        return combinedService.getUsersWithSimilarRecipes(userId);
    }

    /**
     * GraphQL query to search for recipe IDs by user ID.
     * @return a list of recipe IDs associated with the user
     */
    @QueryMapping
    public List<Integer> searchRecipeIDsByUser(@Argument Long userId) {
        return combinedService.searchRecipeIDsByUser(userId);
    }

    /**
     * GraphQL query to search for recipes by user ID.
     * @return a list of RecipeDTO objects associated with the user
     */
    @QueryMapping
    public List<RecipeDTO> searchRecipesByUser(@Argument Long userId) {
        return combinedService.searchRecipesByUser(userId);
    }

    /**
     * GraphQL query to get users with their recipes and ingredients.
     * @return a list of UserWithRecipes objects containing users and their recipes with ingredients
     */
    @QueryMapping
    public List<UserWithRecipes> getUsersWithRecipesAndIngredients() {
        return combinedService.getUsersWithRecipesAndIngredients();
    }

    /**
     * GraphQL query to get the most favorite recipes.
     * @return a list of RecipeDTO objects representing the most favorite recipes
     */
    @QueryMapping
    public List<RecipeDTO> getMostFavoriteRecipes(@Argument int amount) {
        return combinedService.getMostFavoriteRecipes(amount);
    }
}
