package com.example.console;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import java.util.*;
import com.google.gson.reflect.TypeToken;

public class Main {
    private static final String LOGIN_URL = "http://localhost:8080/api/users/login";
    private static final String RECIPES_URL = "http://localhost:8080/api/recipes";
    private static final String INGREDIENTS_URL = "http://localhost:8080/api/ingredients";
    private static final String USERS_URL = "http://localhost:8080/api/restgraphql"; // URL for graphQL User
    private static String authToken = null; // storing token
    private static String userId = null; // Storing UserID

    // mvn exec:java -Dexec.mainClass="com.example.console.Main" <- for exexuting this mvn project
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask User for Login-Data
        System.out.println("Willkommen! Bitte logge dich ein.");
        System.out.print("Benutzername: ");
        String username = scanner.nextLine();
        System.out.print("Passwort: ");
        String password = scanner.nextLine();

        // Login succesfull
        boolean loginErfolgreich = login(username, password);
        if (!loginErfolgreich) {
            System.out.println("Login fehlgeschlagen! Bitte überprüfe deine Eingaben.");
            scanner.close();
            return;
        }

        //Method for interactive menu
        while (true) {
            printMenu();
            System.out.print("Bitte eine Option wählen (1-6): ");
            
            String option = scanner.nextLine(); 
    
            switch (option) {
                case "1":
                    getRecipes();
                    break;
                case "2":
                    getIngredients();
                    break;
                case "3":
                    viewUser();
                    break;
                case "4":
                    filterRecipes();
                    break;
                case "5":
                    filterMostFavoriteRecipes();
                    break;
                case "6":
                    System.out.println("\u001B[32m Programm wird beendet. Bis bald!\u001B[0m");
                    scanner.close();
                    return;
                default:
                    System.out.println("\u001B[31m Ungültige Eingabe! Bitte eine Zahl zwischen 1-6 eingeben.\u001B[0m");
            }
            
            System.out.println("\nDrücke ENTER, um zum Menü zurückzukehren...");
            scanner.nextLine(); // Wait for input to show menu again
        }

    }

    private static void printMenu() {
        System.out.println("\n\u001B[34m╔══════════════════════════════════╗\u001B[0m");
        System.out.println("\u001B[34m║           Rezept-Manager         ║\u001B[0m");
        System.out.println("\u001B[34m╠══════════════════════════════════╣\u001B[0m");
        System.out.println("\u001B[32m║ 1    - Alle Rezepte anzeigen     ║\u001B[0m");
        System.out.println("\u001B[32m║ 2    - Zutaten anzeigen          ║\u001B[0m");
        System.out.println("\u001B[32m║ 3    - Benutzer einsehen         ║\u001B[0m");
        System.out.println("\u001B[32m║ 4    - Rezeptfilter benutzen     ║\u001B[0m");
        System.out.println("\u001B[32m║ 5    - Beliebteste Rezepte       ║\u001B[0m");
        System.out.println("\u001B[31m║ 6    - Beenden                   ║\u001B[0m");
        System.out.println("\u001B[34m╚══════════════════════════════════╝\u001B[0m");
    }
    

    // Login
    private static boolean login(String username, String password) {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(LOGIN_URL);
            request.setHeader("Content-Type", "application/json");
            request.setHeader("Accept", "*/*");

            // JSON-Body with login Data
            Map<String, String> credentials = new HashMap<>();
            credentials.put("username", username);
            credentials.put("password", password);
            String jsonBody = new Gson().toJson(credentials);
            request.setEntity(new StringEntity(jsonBody));

            // Send Request
            try (CloseableHttpResponse response = httpClient.execute(request)) {
                int statusCode = response.getStatusLine().getStatusCode();

                if (statusCode == 200 || statusCode == 201) {
                    // Storing Auth-Token
                    authToken = response.getFirstHeader("Authorization").getValue();
                    userId = response.getFirstHeader("UserID").getValue();
                    System.out.println("Login erfolgreich!");
                    System.out.println("UserID: " + userId);
                    return true;
                } else {
                    System.out.println("Login fehlgeschlagen! Statuscode: " + statusCode);
                    System.out.println("Antwort: " + EntityUtils.toString(response.getEntity()));
                    return false;
                }
            }
        } catch (Exception e) {
            System.err.println("Fehler beim Login: " + e.getMessage());
            return false;
        }
    }

    // For all menu options
    // Ask user for Showing an attribute
    private static boolean askUser(String question) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(question + " (y/n): ");
        String answer = scanner.nextLine().trim().toLowerCase();
        return answer.equals("y");
    }

    // Menu 1 Get REcipes
    private static void getRecipes() {
        if (authToken == null || userId == null) {
            System.out.println("⚠ Du musst dich zuerst einloggen!");
            return;
        }

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(RECIPES_URL);

            // Auth-Token & UserID in header
            request.setHeader("Authorization", authToken);
            request.setHeader("UserID", userId);
            request.setHeader("Accept", "application/json");

            try (CloseableHttpResponse response = httpClient.execute(request)) {
                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity());

                if (statusCode == 200) {
                    System.out.println(" Rezepte:");

                    // JSON on recipe list and prepare for output
                    List<Recipe> recipes = new Gson().fromJson(responseBody, new TypeToken<List<Recipe>>() {
                    }.getType());
                    for (Recipe recipe : recipes) {
                        System.out.println("ID: " + recipe.getId() + " | Name: " + recipe.getName());
                        System.out.println("   " + recipe.getDescription());
                        System.out.println("------------------------------------");
                    }
                } else {
                    System.out.println("Fehler beim Abrufen der Rezepte! Statuscode: " + statusCode);
                }
            }
        } catch (Exception e) {
            System.err.println("Fehler beim Abrufen der Rezepte: " + e.getMessage());
        }
    }

    // Menu 2 Get Ingredients
    private static void getIngredients() {
        if (authToken == null || userId == null) {
            System.out.println("⚠ Du musst dich zuerst einloggen!");
            return;
        }

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpGet request = new HttpGet(INGREDIENTS_URL);
            request.setHeader("Authorization", authToken);
            request.setHeader("UserID", userId);
            request.setHeader("Accept", "application/json");

            try (CloseableHttpResponse response = httpClient.execute(request)) {
                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity());

                if (statusCode == 200) {
                    System.out.println("Zutaten:");

                    List<Ingredient> ingredients = new Gson().fromJson(responseBody, new TypeToken<List<Ingredient>>() {
                    }.getType());
                    for (Ingredient ingredient : ingredients) {
                        System.out.println("ID: " + ingredient.getId() + " | Name: " + ingredient.getName());
                    }
                } else {
                    System.out.println("Fehler beim Abrufen der Zutaten! Statuscode: " + statusCode);
                }
            }
        } catch (Exception e) {
            System.err.println("Fehler beim Abrufen der Zutaten: " + e.getMessage());
        }
    }

    // Menu 3 User Overview
    private static void viewUser() {
        if (authToken == null || userId == null) {
            System.out.println("Du musst dich zuerst einloggen!");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        List<String> fields = new ArrayList<>();

        System.out.println("👤 Welche Felder möchtest du sehen?");
        boolean showId = askUser("ID anzeigen?");
        boolean showRecipes = askUser("Rezepte anzeigen?");
        boolean showUsername = askUser("Benutzername anzeigen?");

        if (showId)
            fields.add("id");
        if (showRecipes)
            fields.add("recipes");
        if (showUsername)
            fields.add("username");

        if (fields.isEmpty()) {
            System.out.println("⚠ Keine Felder ausgewählt.");
            return;
        }

        // set up GraphQL Query
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("operation", "query");
        requestBody.addProperty("resource", "allUsers");
        requestBody.add("variables", new Gson().toJsonTree(new HashMap<>()));
        requestBody.add("fields", new Gson().toJsonTree(fields));

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost request = new HttpPost(USERS_URL);
            request.setHeader("Authorization", authToken);
            request.setHeader("UserID", userId);
            request.setHeader("Content-Type", "application/json");
            request.setEntity(new StringEntity(new Gson().toJson(requestBody)));

            try (CloseableHttpResponse response = httpClient.execute(request)) {
                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity());

                if (statusCode == 200) {
                    // JSON in Java-Objects
                    JsonObject jsonResponse = new Gson().fromJson(responseBody, JsonObject.class);
                    List<User> users = new Gson().fromJson(
                            jsonResponse.getAsJsonObject("data").getAsJsonArray("allUsers"),
                            new TypeToken<List<User>>() {
                            }.getType());

                    // Head of table
                    System.out.println("User-Daten:");
                    System.out.println("-------------------------------------------------");
                    System.out.printf("| %-5s | %-15s | %-10s |\n", "ID", "Rezepte", "Benutzername");
                    System.out.println("-------------------------------------------------");

                    // User Data in table
                    for (User user : users) {
                        String recipes = user.recipes != null ? user.recipes.toString() : "-";
                        String username = user.username != null ? user.username : "-";
                        System.out.printf("| %-5s | %-15s | %-10s |\n", user.id, recipes, username);
                    }

                    System.out.println("-------------------------------------------------");

                } else {
                    System.out.println("❌ Fehler beim Abrufen der User! Statuscode: " + statusCode);
                }
            }
        } catch (Exception e) {
            System.err.println("Fehler beim Abrufen der User: " + e.getMessage());
        }
    }

    // User Class
    private static class User {
        String id;
        List<Integer> recipes;
        String username;
    }

    // Menu 4 Filter Recipes
    private static void filterRecipes() {
        if (authToken == null || userId == null) {
            System.out.println("⚠ Du musst dich zuerst einloggen!");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        List<String> fields = new ArrayList<>();

        System.out.println("Wähle aus, welche Rezept-Felder du sehen möchtest (y/n):");

        // Ask Recipe Fields
        if (askUser("ID anzeigen?"))
            fields.add("id");
        if (askUser("Name anzeigen?"))
            fields.add("name");
        if (askUser("Beschreibung anzeigen?"))
            fields.add("description");
        if (askUser("Kalorien anzeigen?"))
            fields.add("kcal");
        if (askUser("Fett anzeigen?"))
            fields.add("fett");
        if (askUser("Kohlenhydrate anzeigen?"))
            fields.add("kohlenhydrate");
        if (askUser("Zucker anzeigen?"))
            fields.add("zucker");
        if (askUser("Eiweiß anzeigen?"))
            fields.add("eiweiss");
        if (askUser("Salz anzeigen?"))
            fields.add("salz");

        if (fields.isEmpty()) {
            System.out.println("⚠ Keine Felder ausgewählt.");
            return;
        }

        // GraphQL Body fomat
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("operation", "query");
        requestBody.addProperty("resource", "searchRecipes");
        requestBody.add("variables", new JsonObject());
        requestBody.add("fields", new Gson().toJsonTree(fields));

        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost request = new HttpPost("http://localhost:8080/api/restgraphql");
            request.setHeader("Authorization", authToken);
            request.setHeader("UserID", userId);
            request.setHeader("Content-Type", "application/json");
            request.setEntity(new StringEntity(new Gson().toJson(requestBody)));

            try (CloseableHttpResponse response = httpClient.execute(request)) {
                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity());

                if (statusCode == 200) {
                    JsonObject jsonResponse = new Gson().fromJson(responseBody, JsonObject.class);

                    // Check if server answer is correct
                    if (!jsonResponse.has("data") || !jsonResponse.getAsJsonObject("data").has("searchRecipes")) {
                        System.out.println("Fehler: Server-Antwort enthält nicht die erwartete Struktur.");
                        System.out.println("Antwort: " + responseBody); // For Debugging
                        return;
                    }

                    JsonArray recipesArray = jsonResponse.getAsJsonObject("data").getAsJsonArray("searchRecipes");
                    List<Recipe> recipes = new Gson().fromJson(recipesArray, new TypeToken<List<Recipe>>() {
                    }.getType());

                    // print Recipe
                    printRecipeList(recipes, fields);
                } else {
                    System.out.println("Fehler beim Abrufen der Rezepte! Statuscode: " + statusCode);
                    System.out.println("Antwort: " + responseBody);
                }
            }
        } catch (Exception e) {
            System.err.println("Fehler beim Abrufen der Rezepte: " + e.getMessage());
        }
    }

    // Print Recipe List based on the filter
    private static void printRecipeList(List<Recipe> recipes, List<String> fields) {
        System.out.println("Gefilterte Rezept-Daten:");
    
        for (Recipe recipe : recipes) {
            // dynamic output of all fields
            if (fields.contains("id")) System.out.println("ID: " + recipe.getId());
            if (fields.contains("name")) System.out.println("Name: " + recipe.getName());
            if (fields.contains("description")) System.out.println("Beschreibung: " + recipe.getDescription());
            if (fields.contains("kcal")) System.out.println("Kalorien: " + recipe.getKcal());
            if (fields.contains("fett")) System.out.println("Fett: " + recipe.getFett());
            if (fields.contains("kohlenhydrate")) System.out.println("Kohlenhydrate: " + recipe.getKohlenhydrate());
            if (fields.contains("zucker")) System.out.println("Zucker: " + recipe.getZucker());
            if (fields.contains("eiweiss")) System.out.println("Eiweiß: " + recipe.getEiweiss());
            if (fields.contains("salz")) System.out.println("Salz: " + recipe.getSalz());
    
            System.out.println("------------------------------------");
        }
    }

    // Menu 5 most favorite recipes
    private static void filterMostFavoriteRecipes() {
        if (authToken == null || userId == null) {
            System.out.println("Du musst dich zuerst einloggen!");
            return;
        }
    
        Scanner scanner = new Scanner(System.in);
        List<String> fields = new ArrayList<>();
    
        // Number of favorite recipes input by client
        System.out.print("Wie viele der beliebtesten Rezepte möchtest du sehen? ");
        int amount = scanner.nextInt();
        scanner.nextLine();
    
        System.out.println("Wähle aus, welche Rezept-Felder du sehen möchtest (y/n):");
    
        // Filter recipe Fields
        if (askUser("ID anzeigen?")) fields.add("id");
        if (askUser("Name anzeigen?")) fields.add("name");
        if (askUser("Beschreibung anzeigen?")) fields.add("description");
        if (askUser("Kalorien anzeigen?")) fields.add("kcal");
        if (askUser("Fett anzeigen?")) fields.add("fett");
        if (askUser("Kohlenhydrate anzeigen?")) fields.add("kohlenhydrate");
        if (askUser("Zucker anzeigen?")) fields.add("zucker");
        if (askUser("Eiweiß anzeigen?")) fields.add("eiweiss");
        if (askUser("Salz anzeigen?")) fields.add("salz");
    
        if (fields.isEmpty()) {
            System.out.println("⚠ Keine Felder ausgewählt.");
            return;
        }
    
        // Format of graphql body correctly
        JsonObject requestBody = new JsonObject();
        requestBody.addProperty("operation", "query");
        requestBody.addProperty("resource", "getMostFavoriteRecipes");
    
        // set variables
        JsonObject variables = new JsonObject();
        variables.addProperty("amount", amount);
        requestBody.add("variables", variables);
    
        requestBody.add("fields", new Gson().toJsonTree(fields));
    
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {
            HttpPost request = new HttpPost("http://localhost:8080/api/restgraphql");
            request.setHeader("Authorization", authToken);
            request.setHeader("UserID", userId);
            request.setHeader("Content-Type", "application/json");
            request.setEntity(new StringEntity(new Gson().toJson(requestBody)));
    
            try (CloseableHttpResponse response = httpClient.execute(request)) {
                int statusCode = response.getStatusLine().getStatusCode();
                String responseBody = EntityUtils.toString(response.getEntity());
    
                if (statusCode == 200) {
                    JsonObject jsonResponse = new Gson().fromJson(responseBody, JsonObject.class);
    
                    // Check if server answer is correct
                    if (!jsonResponse.has("data") || !jsonResponse.getAsJsonObject("data").has("getMostFavoriteRecipes")) {
                        System.out.println("Fehler: Server-Antwort enthält nicht die erwartete Struktur.");
                        System.out.println("Antwort: " + responseBody);
                        return;
                    }
    
                    JsonArray recipesArray = jsonResponse.getAsJsonObject("data").getAsJsonArray("getMostFavoriteRecipes");
                    List<Recipe> recipes = new Gson().fromJson(recipesArray, new TypeToken<List<Recipe>>() {}.getType());
    
                    // print recipe table
                    printRecipeList(recipes, fields);
                } else {
                    System.out.println("Fehler beim Abrufen der beliebtesten Rezepte! Statuscode: " + statusCode);
                    System.out.println("Antwort: " + responseBody);
                }
            }
        } catch (Exception e) {
            System.err.println("Fehler beim Abrufen der beliebtesten Rezepte: " + e.getMessage());
        }
    }
    
    
}
