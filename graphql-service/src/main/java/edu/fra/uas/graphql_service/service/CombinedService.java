package edu.fra.uas.graphql_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.fra.uas.graphql_service.dto.RecipeDTO;
import edu.fra.uas.graphql_service.dto.UserDTO;
import edu.fra.uas.graphql_service.dto.UserWithRecipes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CombinedService {

    private static final Logger log = LoggerFactory.getLogger(CombinedService.class);

    @Autowired
    private UserService userService;

    @Autowired
    private RecipeService recipeService;

    /**
     * Retrieves users with similar recipes.
     * @return List of users with similar recipes.
     */
    public List<UserDTO> getUsersWithSimilarRecipes(Long userId) {
        log.debug("Retrieving users with similar recipes for userId: {}", userId);

        UserDTO user = userService.getUserById(userId);
        if (user == null) {
            log.error("User not found with ID: {}", userId);
            throw new RuntimeException("User not found with ID: " + userId);
        }

        List<UserDTO> allUsers = userService.getAllUsers();
        List<UserDTO> similarUsers = new ArrayList<>();

        // Retrieve recipes of the specified user
        List<Integer> userRecipes = user.getRecipes();

        for (UserDTO otherUser : allUsers) {
            if (!otherUser.getId().equals(userId)) {
                // Check if there is an overlap in recipe lists
                boolean hasCommonRecipes = otherUser.getRecipes().stream()
                        .anyMatch(userRecipes::contains);

                if (hasCommonRecipes) {
                    similarUsers.add(otherUser);
                }
            }
        }

        log.debug("Found {} users with similar recipes for userId: {}", similarUsers.size(), userId);
        return similarUsers;
    }

    /**
     * Retrieves recipe IDs by user ID.
     * @return List of recipe IDs associated with the user.
     */
    public List<Integer> searchRecipeIDsByUser(Long userId) {
        log.debug("Retrieving recipe IDs for userId: {}", userId);
        // Retrieve user with their recipe IDs
        UserDTO user = userService.getUserById(userId);
        if (user == null) {
            log.error("User not found with ID: {}", userId);
            throw new RuntimeException("User not found with ID: " + userId);
        }

        // Return list of recipe IDs of the user
        List<Integer> recipeIds = user.getRecipes() != null ? user.getRecipes() : Collections.emptyList();
        log.debug("Found {} recipe IDs for userId: {}", recipeIds.size(), userId);
        return recipeIds;
    }

    /**
     * Retrieves recipes by user ID.
     * @return List of RecipeDTO objects associated with the user.
     */
    public List<RecipeDTO> searchRecipesByUser(Long userId) {
        log.debug("Retrieving recipes for userId: {}", userId);
        // Retrieve user with their recipe IDs
        List<Integer> recipeIds = searchRecipeIDsByUser(userId);

        if (recipeIds.isEmpty()) {
            log.debug("No recipes found for userId: {}", userId);
            return Collections.emptyList(); // No recipes found
        }

        // Retrieve recipe details for each ID and store in a list
        List<RecipeDTO> userRecipes = new ArrayList<>();
        for (Integer recipeId : recipeIds) {
            RecipeDTO recipe = recipeService.getRecipeById(recipeId.longValue());
            if (recipe != null) {
                userRecipes.add(recipe);
            }
        }
        log.debug("Found {} recipes for userId: {}", userRecipes.size(), userId);
        return userRecipes;
    }

    /**
     * Retrieves users with their recipes and ingredients.
     * @return List of UserWithRecipes objects containing users and their recipes with ingredients.
     */
    public List<UserWithRecipes> getUsersWithRecipesAndIngredients() {
        log.debug("Retrieving users with their recipes and ingredients");
        List<UserDTO> users = userService.getAllUsers();
        List<UserWithRecipes> userWithRecipesList = new ArrayList<>();

        for (UserDTO user : users) {
            List<Integer> recipeIds = user.getRecipes();
            List<RecipeDTO> recipes = new ArrayList<>();
            if (recipeIds != null) {
                for (Integer recipeId : recipeIds) {
                    RecipeDTO recipe = recipeService.getRecipeById(recipeId.longValue());
                    if (recipe != null) {
                        recipes.add(recipe);
                    }
                }
            }
            userWithRecipesList.add(new UserWithRecipes(user, recipes));
        }
        log.debug("Found {} users with their recipes and ingredients", userWithRecipesList.size());
        return userWithRecipesList;
    }

    /**
     * Retrieves the most favorite recipes (n as amount of most favorite recipes).
     * @return List of RecipeDTO objects representing the most favorite recipes.
     */
    public List<RecipeDTO> getMostFavoriteRecipes(int n) {
        log.debug("Retrieving the top {} most favorite recipes", n);
        List<UserDTO> users = userService.getAllUsers();
        Map<Integer, Integer> recipeCount = new HashMap<>();

        // Collect all recipe IDs from all users and count their frequency
        for (UserDTO user : users) {
            List<Integer> recipeIds = user.getRecipes();
            if (recipeIds != null) {
                for (Integer recipeId : recipeIds) {
                    recipeCount.put(recipeId, recipeCount.getOrDefault(recipeId, 0) + 1);
                }
            }
        }

        // Sort recipe IDs by frequency
        List<Integer> sortedRecipeIds = new ArrayList<>(recipeCount.keySet());
        sortedRecipeIds.sort((a, b) -> recipeCount.get(b) - recipeCount.get(a)); // Sort in descending order

        // Retrieve the top `n` most used recipe IDs
        List<RecipeDTO> mostFavoriteRecipes = new ArrayList<>();
        for (int i = 0; i < Math.min(n, sortedRecipeIds.size()); i++) {
            RecipeDTO recipe = recipeService.getRecipeById(sortedRecipeIds.get(i).longValue()); // Typecast Integer -> Long
            if (recipe != null) {
                mostFavoriteRecipes.add(recipe);
            }
        }
        log.debug("Found {} most favorite recipes", mostFavoriteRecipes.size());
        return mostFavoriteRecipes;
    }
}
