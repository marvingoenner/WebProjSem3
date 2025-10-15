package edu.fra.uas.user_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.fra.uas.user_service.JWtAuth.JwtService;
import edu.fra.uas.user_service.model.User;
import edu.fra.uas.user_service.service.UserService;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    // Register User
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestBody(required = false) User user) {

        // 400 Bad Request → If the request body is missing or invalid
        if (user == null || user.getUsername() == null || user.getPassword() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap("error", "Username and password are required"));
        }

        // Create User
        User createdUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser); // 201 Created
    }

    // Create User
    @PostMapping
    public ResponseEntity<?> createUser(
            @RequestHeader(value = "Authorization", required = false) String token,
            @RequestBody(required = false) User user) {

        // 400 Bad Request → If the request body is missing or invalid
        if (user == null || user.getUsername() == null || user.getPassword() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap("error", "Username and password are required"));
        }

        // Create User
        User createdUser = userService.createUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdUser); // 201 Created
    }

    // Update User
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(
            @RequestHeader(value = "UserID", required = false) String userIdHeader,
            @PathVariable Long id,
            @RequestBody User updatedUser) {

        // Parse the UserID from the header
        try {
            Long authenticatedUserId = Long.parseLong(userIdHeader);

            // Only allow updates if the authenticated user is the Admin (User ID 1)
            if (!authenticatedUserId.equals(1L)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Only the admin can update users."); // 403 Forbidden
            }
        } catch (NumberFormatException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Invalid UserID format"); // 400 Bad Request
        }

        // Find user (404 Not Found)
        User existingUser = userService.getUserById(id);
        if (existingUser == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found");
        }

        // Ensure ID is preserved
        updatedUser.setId(id);

        // Update the user
        User user = userService.updateUser(id, updatedUser);
        return ResponseEntity.ok(user); // 200 OK
    }

    // Delete User
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id,
                                           @RequestHeader(value = "UserID", required = false) String userIdHeader) {

        // Parse the UserID from the header
        try {
            Long authenticatedUserId = Long.parseLong(userIdHeader);

            // Only allow deletion if the authenticated user is the Admin (User ID 1)
            if (!authenticatedUserId.equals(1L)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); // 403 Forbidden
            }
        } catch (NumberFormatException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build(); // 400 Bad Request (Invalid UserID format)
        }

        // Check if the user exists (404 Not Found)
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // Delete the user
        userService.deleteUser(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    // Get all users
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(
            @RequestHeader(value = "Authorization", required = false) String token) {

        // Fetch all users
        List<User> users = userService.getAllUsers();

        return ResponseEntity.ok(users); // Always return 200 OK, even if the list is empty
    }

    // Get user by ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id,
                                            @RequestHeader(value = "Authorization", required = false) String token) {

        // Check if the user exists
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 404 Not Found
        }

        // Return user object without password
        User userWithoutPassword = new User(user.getId(), user.getUsername(), null, user.getRecipes());

        return ResponseEntity.ok(userWithoutPassword); // 200 OK
    }

    // Get User (ID) recipes
    @GetMapping("/{id}/recipes")
    public ResponseEntity<List<Integer>> getUserRecipeIDs(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user.getRecipes());
    }

    // Login
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody(required = false) User loginRequest) {

        // 400 Bad Request → If the request body is missing or empty
        if (loginRequest == null || loginRequest.getUsername() == null || loginRequest.getPassword() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Collections.singletonMap("error", "Username and password are required"));
        }

        // Perform user and password validation
        boolean isValidUser = userService.loginUser(loginRequest.getUsername(), loginRequest.getPassword());

        if (!isValidUser) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Collections.singletonMap("error", "Invalid username or password"));
        }

        // Retrieve user to get the ID for the token
        User user = userService.getUserByUsername(loginRequest.getUsername());

        // Generate token
        String token = jwtService.generateToken(user.getId());

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + token);
        headers.set("UserID", String.valueOf(user.getId()));

        return ResponseEntity.ok()
                .headers(headers)
                .body(Collections.singletonMap("message", "Login successful"));
    }

    // Logout
    @PostMapping("/logout")
    public ResponseEntity<Void> logoutUser() {
        // Always return 200 OK – no need to validate anything
        return ResponseEntity.ok().build();
    }

    // Validate token
    @PostMapping("/validate-token")
    public ResponseEntity<Long> validateToken(@RequestHeader("Authorization") String token) {
        try {
            token = token.replace("Bearer ", "");
            Long userId = jwtService.validateToken(token);
            return ResponseEntity.ok(userId); // Return only a Long
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(-1L); // -1 instead of null
        }
    }

    // Helper class for JSON response with token
    class LoginResponse {
        private String token;

        public LoginResponse(String token) {
            this.token = token;
        }

        public String getToken() {
            return token;
        }
    }

    // Methods for favorite list

    // Retrieving a user's favorites list
    @GetMapping("/{id}/favorites")
    public ResponseEntity<List<Integer>> getUserFavorites(@PathVariable Long id) {
        List<Integer> favorites = userService.getUserFavorites(id);
        return favorites != null ? ResponseEntity.ok(favorites)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
    }

    // Add a recipe to favorites
    @PostMapping("/{id}/favorites")
    public ResponseEntity<Void> addFavorite(@PathVariable Long id, @RequestBody Map<String, Integer> requestBody) {
        Integer recipeId = requestBody.get("recipeId");

        if (recipeId == null) {
            return ResponseEntity.badRequest().build(); // 400 Bad Request if recipeId is missing
        }

        boolean added = userService.addFavorite(id, recipeId);

        if (!added) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build(); // 409 Conflict if recipe already exists
        }

        return ResponseEntity.status(HttpStatus.CREATED).build(); // 201 Created if successful
    }

    // Remove a recipe from the favorites
    @DeleteMapping("/{id}/favorites/{recipeId}")
    public ResponseEntity<Void> removeFavorite(@PathVariable Long id, @PathVariable int recipeId) {
        boolean success = userService.removeFavorite(id, recipeId);

        if (success) {
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // 404 Not Found
        }
    }
}