package edu.fra.uas.recipe_service; 

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main class for the Recipe Service application.
 */
@SpringBootApplication // Marks this class as a Spring Boot application and enables auto-configuration
public class RecipeServiceApplication {

    /**
     * The main entry point of the Spring Boot application.
     * This method starts the application by calling SpringApplication.run().
     *
     * @param args Command-line arguments passed when the application starts.
     */
    public static void main(String[] args) {
        SpringApplication.run(RecipeServiceApplication.class, args); // Starts the Spring Boot application
    }

}
