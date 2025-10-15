package edu.fra.uas.api_gateway.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping
public class GatewayController {

    private static final Logger log = LoggerFactory.getLogger(GatewayController.class);

    private final String recipeServiceUrl = "http://localhost:8081"; // URL for the recipe service
    private final String userServiceUrl = "http://localhost:8082"; // URL for the user service
    private final String graphqlServiceUrl = "http://localhost:8083/graphql"; // URL for the GraphQL service

    private final WebClient webClient = WebClient.builder().baseUrl(graphqlServiceUrl).build(); // WebClient for GraphQL
                                                                                                // requests

    // Forwarding for Recipes
    @RequestMapping("/api/recipes/**")
    public ResponseEntity<Object> forwardToRecipeService(HttpServletRequest request,
            @RequestBody(required = false) String body,
            @RequestHeader Map<String, String> headers) {
        String targetUrl = buildTargetUrl(recipeServiceUrl, request);
        log.debug("Forwarding RECIPES request: [Method: {}, URL: {}, Headers: {}, Body: {}]",
                request.getMethod(), targetUrl, headers, body);
        return forwardRequest(targetUrl, headers, body, request.getMethod());
    }

    // Forwarding for Ingredients
    @RequestMapping("/api/ingredients/**")
    public ResponseEntity<Object> forwardToIngredientService(HttpServletRequest request,
            @RequestBody(required = false) String body,
            @RequestHeader Map<String, String> headers) {
        String targetUrl = buildTargetUrl(recipeServiceUrl, request);
        log.debug("Forwarding INGREDIENTS request: [Method: {}, URL: {}, Headers: {}, Body: {}]",
                request.getMethod(), targetUrl, headers, body);
        return forwardRequest(targetUrl, headers, body, request.getMethod());
    }

    @RequestMapping("/api/users/**")
    public ResponseEntity<Object> forwardToUserService(HttpServletRequest request,
            @RequestBody(required = false) String body,
            @RequestHeader Map<String, String> headers) {
        String targetUrl = buildTargetUrl(userServiceUrl, request);

        log.debug("Forwarding USERS request: [Method: {}, URL: {}, Headers: {}, Body: {}]",
                request.getMethod(), targetUrl, headers, body);

        boolean restrictedMethod = request.getMethod().equalsIgnoreCase("POST")
                && request.getRequestURI().equals("/api/users")
                || request.getMethod().equalsIgnoreCase("PUT") && request.getRequestURI().startsWith("/api/users/")
                || request.getMethod().equalsIgnoreCase("DELETE") && request.getRequestURI().startsWith("/api/users/");

        // Extract the UserID from the header or fall back to
        // request.getAttribute("UserID")
        String userIdHeader = headers.get("UserID");
        if (userIdHeader == null) {
            userIdHeader = (String) request.getAttribute("UserID");
        }

        if (restrictedMethod) {
            if (userIdHeader == null || !userIdHeader.equals("1")) {
                log.warn("Unauthorized attempt to modify users. UserID: {}", userIdHeader);
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(Collections.singletonMap("error", "Only admin (UserID 1) can perform this action."));
            }
        }

        return forwardRequest(targetUrl, headers, body, request.getMethod());
    }

    // Forwarding for GraphQL with `/api/graphql`
    @RequestMapping("/api/graphql")
    public ResponseEntity<Object> forwardToGraphqlApiService(HttpServletRequest request,
            @RequestBody String body,
            @RequestHeader Map<String, String> headers) {
        log.debug("Forwarding API GRAPHQL request: [Method: {}, URL: {}, Headers: {}, Body: {}]",
                request.getMethod(), graphqlServiceUrl, headers, body);
        return forwardRequest(graphqlServiceUrl, headers, body, request.getMethod());
    }

    /**
     * REST to GraphQL conversion.
     * 
     * @return ResponseEntity with the GraphQL response.
     */
    @PostMapping("/api/restgraphql")
    public ResponseEntity<Object> convertRestToGraphQL(
            @RequestBody Map<String, Object> requestBody,
            @RequestHeader Map<String, String> headers) {

        log.debug("Received REST request for GraphQL conversion: Headers={}, Body={}", headers, requestBody);

        // Ensure operationType and resource are valid strings
        String operationType = requestBody.get("operation") instanceof String ? (String) requestBody.get("operation")
                : null;
        String resource = requestBody.get("resource") instanceof String ? (String) requestBody.get("resource") : null;

        // Ensure fields is a valid list of strings
        List<String> fields = new ArrayList<>();
        if (requestBody.get("fields") instanceof List<?>) {
            List<?> rawFields = (List<?>) requestBody.get("fields");
            for (Object item : rawFields) {
                if (item instanceof String) {
                    fields.add((String) item);
                }
            }
        }

        log.debug("Extracted operationType: {}, resource: {}, fields: {}", operationType, resource, fields);

        if (operationType == null || resource == null) {
            log.error("Missing required fields: operationType={}, resource={}", operationType, resource);
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", "Missing operation or resource"));
        }

        // Ensure variables is a valid Map<String, Object>
        Map<String, Object> variables = new HashMap<>();
        if (requestBody.get("variables") instanceof Map<?, ?>) {
            Map<?, ?> rawVariables = (Map<?, ?>) requestBody.get("variables");
            for (Map.Entry<?, ?> entry : rawVariables.entrySet()) {
                if (entry.getKey() instanceof String) {
                    variables.put((String) entry.getKey(), entry.getValue());
                }
            }
        }

        String graphqlQuery = buildGraphQLQuery(operationType, resource, variables, fields);

        if (graphqlQuery == null) {
            log.error("Invalid operationType or resource provided: operationType={}, resource={}", operationType,
                    resource);
            return ResponseEntity.badRequest().body(Collections.singletonMap("error", "Invalid operation or resource"));
        }

        Map<String, Object> graphqlRequest = new HashMap<>();
        graphqlRequest.put("query", graphqlQuery);
        graphqlRequest.put("variables", variables);

        return webClient.post()
                .uri("")
                .headers(httpHeaders -> headers.forEach(httpHeaders::set))
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(graphqlRequest)
                .retrieve()
                .toEntity(Object.class)
                .block();
    }

    // Builds a GraphQL query string based on the provided parameters
    private String buildGraphQLQuery(String operationType, String resource, Map<String, Object> variables,
            List<String> fields) {
        if (operationType == null || resource == null) {
            return null;
        }

        // Set default fields if none are provided
        if (fields == null || fields.isEmpty()) {
            fields = List.of("id"); // Default to only using the ID if no fields are provided
        }

        String fieldsString = String.join(" ", fields);

        // Check if variables are present
        String variablesString = "";
        if (!variables.isEmpty()) {
            StringBuilder varDeclarations = new StringBuilder();
            StringBuilder varUsages = new StringBuilder();

            for (Map.Entry<String, Object> entry : variables.entrySet()) {
                String key = entry.getKey();
                String valueType = inferGraphQLType(entry.getValue()); // Determine the type of the variable
                varDeclarations.append("$").append(key).append(": ").append(valueType).append(", ");
                varUsages.append(key).append(": $").append(key).append(", ");
            }

            // Remove the last comma and space
            String varDecl = varDeclarations.substring(0, varDeclarations.length() - 2);
            String varUse = varUsages.substring(0, varUsages.length() - 2);

            variablesString = String.format("(%s)", varDecl);
            resource = String.format("%s(%s)", resource, varUse);
        }

        switch (operationType.toLowerCase()) {
            case "query":
                return String.format("query%s { %s { %s } }", variablesString, resource, fieldsString);
            case "mutation":
                return String.format("mutation%s { create%s(input: $input) { %s } }", variablesString,
                        capitalize(resource), fieldsString);
            default:
                return null;
        }
    }

    // Capitalizes the first letter of a string
    private String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    // Infers the GraphQL type based on the value's Java type
    private String inferGraphQLType(Object value) {
        if (value instanceof Integer) {
            return "Int!";
        } else if (value instanceof Double || value instanceof Float) {
            return "Float!";
        } else if (value instanceof Boolean) {
            return "Boolean!";
        } else if (value instanceof String) {
            // If the string format indicates an ID (e.g., only numbers), mark it as ID!
            if (value.toString().matches("^\\d+$")) {
                return "ID!";
            }
            return "String!";
        }
        return "String!"; // Default value
    }

    // Builds the target URL for forwarding
    private String buildTargetUrl(String baseUrl, HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        String queryString = request.getQueryString();
        String fullUrl = queryString != null ? baseUrl + requestUri + "?" + queryString : baseUrl + requestUri;
        log.debug("Constructed target URL: {}", fullUrl);
        return fullUrl;
    }

    // Forwards the request to the target URL
    private ResponseEntity<Object> forwardRequest(String url, Map<String, String> headers, String body, String method) {
        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setAll(headers);

        // Set default Content-Type if missing
        if (!httpHeaders.containsKey(HttpHeaders.CONTENT_TYPE)) {
            httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        }

        try {
            RestTemplate restTemplate = new RestTemplate();

            // Use ResponseExtractor for a 1:1 forwarding
            return restTemplate.execute(
                    url,
                    HttpMethod.valueOf(method),
                    request -> {
                        // Copy request headers
                        httpHeaders.forEach(
                                (key, values) -> values.forEach(value -> request.getHeaders().add(key, value)));

                        // Write the body
                        if (body != null) {
                            request.getBody().write(body.getBytes());
                        }
                    },
                    response -> {
                        // Copy the response status, headers, and body
                        HttpHeaders responseHeaders = new HttpHeaders();
                        response.getHeaders().forEach((key, values) -> responseHeaders.put(key, values));

                        byte[] responseBody = response.getBody() != null ? response.getBody().readAllBytes() : null;
                        HttpStatusCode statusCode = response.getStatusCode();

                        // Handle empty response bodies and plain/text bodies
                        if (responseBody == null || responseBody.length == 0) {
                            return new ResponseEntity<>(null, responseHeaders, statusCode);
                        } else {
                            MediaType contentType = responseHeaders.getContentType();
                            if (contentType != null && contentType.equals(MediaType.TEXT_PLAIN)) {
                                return new ResponseEntity<>(new String(responseBody), responseHeaders, statusCode);
                            } else {
                                return new ResponseEntity<>(new String(responseBody), responseHeaders, statusCode);
                            }
                        }
                    });
        } catch (HttpClientErrorException e) {
            // Handle 4xx errors
            return ResponseEntity.status(e.getStatusCode())
                    .headers(e.getResponseHeaders())
                    .body(e.getResponseBodyAsString());
        } catch (HttpServerErrorException e) {
            // Handle 5xx errors
            return ResponseEntity.status(e.getStatusCode())
                    .headers(e.getResponseHeaders())
                    .body(e.getResponseBodyAsString());
        } catch (Exception e) {
            log.error("Error during forwarding request to " + url, e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Collections.singletonMap("error", e.getMessage()));
        }
    }
}