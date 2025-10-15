package edu.fra.uas.user_service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import edu.fra.uas.user_service.model.User;
import edu.fra.uas.user_service.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    @Autowired
    UserRepository userRepository;

    // Retrieve all users
    public List<User> getAllUsers() {
        log.debug("Fetching all users from the repository.");
        return userRepository.findAll();
    }

    // Retrieve user by ID
    public User getUserById(Long id) {
        log.debug("Fetching user with ID: {}", id);
        User user = userRepository.findById(id);
        if (user == null) {
            log.debug("No user found with ID: {}", id);
        }
        return user;
    }

    // Create a new user
    public User createUser(User user) {
        log.debug("Creating a new user: {}", user.getUsername());
        User savedUser = userRepository.save(user);
        log.debug("User successfully created: {}", savedUser);
        return savedUser;
    }

    // Update an existing user
    public User updateUser(Long id, User updatedUser) {
        log.debug("Updating user with ID: {}", id);
        User savedUser = userRepository.update(id, updatedUser);
        log.debug("User successfully updated: {}", savedUser);
        return savedUser;
    }

    // Delete a user
    public void deleteUser(Long id) {
        log.debug("Deleting user with ID: {}", id);
        userRepository.delete(id);
        log.debug("User with ID {} successfully deleted.", id);
    }

    // Log in a user
    public boolean loginUser(String username, String password) {
        log.debug("User attempting to log in: {}", username);
        User user = userRepository.findByUsername(username);

        if (user != null && user.getPassword() != null && user.getPassword().equals(password)) {
            log.debug("Login successful for user: {}", username);
            return true;
        } else {
            log.debug("Login failed for user: {}", username);
            return false;
        }
    }

    // Log out a user
    public boolean logoutUser(Long id) {
        log.debug("Logging out user with ID: {}", id);
        User user = userRepository.findById(id);
        if (user != null) {
            log.debug("User with ID {} successfully logged out.", id);
            return true;
        } else {
            log.debug("User with ID {} not found.", id);
            return false;
        }
    }

    public List<Integer> getUserFavorites(Long userId) {
        log.debug("Fetching favorites for user ID: {}", userId);
        User user = userRepository.findById(userId);
        if (user == null) {
            log.warn("User with ID {} not found.", userId);
            return null;
        }
        return user.getRecipes();
    }

    public boolean addFavorite(Long userId, int recipeId) {
        log.debug("Adding recipe {} to favorites for user ID: {}", recipeId, userId);
        User user = userRepository.findById(userId);
        if (user == null) {
            log.warn("User with ID {} not found.", userId);
            return false; // User not found
        }
        if (user.getRecipes().contains(recipeId)) {
            log.warn("Recipe {} is already in favorites for user ID: {}", recipeId, userId);
            return false; // Recipe already exists
        }
        user.addRecipe(recipeId);
        userRepository.update(userId, user);
        return true;
    }

    public boolean removeFavorite(Long userId, int recipeId) {
        log.debug("Attempting to remove recipe {} from favorites for user ID: {}", recipeId, userId);

        // Retrieve the user
        User user = userRepository.findById(userId);
        if (user == null) {
            log.warn("User with ID {} not found.", userId);
            return false; // User does not exist
        }

        // Ensure the favorites list exists and is modifiable
        if (user.getRecipes() == null) {
            log.warn("User {} has no initialized favorites list.", userId);
            return false; // No favorites list found
        }

        List<Integer> favoriteRecipes = new ArrayList<>(user.getRecipes()); // Create a modifiable copy of the list

        // Check if the recipe is in the favorites list
        if (!favoriteRecipes.contains(recipeId)) {
            log.warn("Recipe {} not found in favorites for user ID: {}. Current favorites: {}", recipeId, userId,
                    favoriteRecipes);
            return false; // Recipe is not in the favorites list
        }

        // Remove the recipe from the favorites list
        boolean removed = favoriteRecipes.remove(Integer.valueOf(recipeId)); // Ensures that the object is removed and
                                                                             // not an index
        if (!removed) {
            log.error("Unexpected error: Could not remove recipe {} from favorites for user ID: {}", recipeId, userId);
            return false;
        }

        // Update the user’s favorites list
        user.setRecipes(new ArrayList<>(favoriteRecipes));
        userRepository.update(userId, user);

        log.info("Successfully removed recipe {} from favorites for user ID: {}. Updated favorites: {}", recipeId,
                userId, favoriteRecipes);
        return true;
    }

    // Find user by username
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}