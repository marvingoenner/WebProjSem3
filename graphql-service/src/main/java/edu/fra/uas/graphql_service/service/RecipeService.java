package edu.fra.uas.graphql_service.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import edu.fra.uas.graphql_service.dto.RecipeDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Arrays;

@Service
public class RecipeService {

    private static final Logger log = LoggerFactory.getLogger(RecipeService.class);

    private final String RECIPE_SERVICE_URL = "http://localhost:8080/api/";
    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Retrieves all recipes.
     * 
     * @return List of RecipeDTO objects.
     */
    public List<RecipeDTO> getAllRecipes() {
        String url = RECIPE_SERVICE_URL + "/recipes";

        HttpHeaders headers = new HttpHeaders();
        headers.set("RecipeService182957918275812", "true");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        log.debug("Sending request to URL: {}", url);
        ResponseEntity<RecipeDTO[]> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                RecipeDTO[].class);

        log.debug("Received response with status: {}", response.getStatusCode());
        return Arrays.asList(response.getBody());
    }

    /**
     * Retrieves a recipe by its ID.
     * 
     * @return RecipeDTO object.
     */
    public RecipeDTO getRecipeById(Long id) {
        String url = RECIPE_SERVICE_URL + "/recipes/" + id;

        HttpHeaders headers = new HttpHeaders();
        headers.set("RecipeService182957918275812", "true");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        log.debug("Sending request to URL: {}", url);
        ResponseEntity<RecipeDTO> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                RecipeDTO.class);

        log.debug("Received response with status: {}", response.getStatusCode());
        return response.getBody();
    }

    /**
     * Searches for recipes based on various criteria.
     * 
     * @return List of RecipeDTO objects matching the search criteria.
     */
    public List<RecipeDTO> searchRecipes(String name, Double minKcal, Double maxKcal, Double minFett, Double maxFett,
            Double minKohlenhydrate, Double maxKohlenhydrate, Double minZucker, Double maxZucker,
            Double minEiweiss, Double maxEiweiss, Double maxSalz, String ingredient, String descriptionContains) {
        StringBuilder urlBuilder = new StringBuilder(RECIPE_SERVICE_URL + "/recipes/search?");
        if (name != null)
            urlBuilder.append("name=").append(name).append("&");
        if (minKcal != null)
            urlBuilder.append("minKcal=").append(minKcal).append("&");
        if (maxKcal != null)
            urlBuilder.append("maxKcal=").append(maxKcal).append("&");
        if (minFett != null)
            urlBuilder.append("minFett=").append(minFett).append("&");
        if (maxFett != null)
            urlBuilder.append("maxFett=").append(maxFett).append("&");
        if (minKohlenhydrate != null)
            urlBuilder.append("minKohlenhydrate=").append(minKohlenhydrate).append("&");
        if (maxKohlenhydrate != null)
            urlBuilder.append("maxKohlenhydrate=").append(maxKohlenhydrate).append("&");
        if (minZucker != null)
            urlBuilder.append("minZucker=").append(minZucker).append("&");
        if (maxZucker != null)
            urlBuilder.append("maxZucker=").append(maxZucker).append("&");
        if (minEiweiss != null)
            urlBuilder.append("minEiweiss=").append(minEiweiss).append("&");
        if (maxEiweiss != null)
            urlBuilder.append("maxEiweiss=").append(maxEiweiss).append("&");
        if (maxSalz != null)
            urlBuilder.append("maxSalz=").append(maxSalz).append("&");
        if (ingredient != null)
            urlBuilder.append("ingredient=").append(ingredient).append("&");
        if (descriptionContains != null)
            urlBuilder.append("descriptionContains=").append(descriptionContains).append("&");

        String url = urlBuilder.substring(0, urlBuilder.length() - 1);

        HttpHeaders headers = new HttpHeaders();
        headers.set("RecipeService182957918275812", "true");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        log.debug("Sending request to URL: {}", url);
        ResponseEntity<RecipeDTO[]> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                entity,
                RecipeDTO[].class);

        log.debug("Received response with status: {}", response.getStatusCode());
        return Arrays.asList(response.getBody());
    }
}
