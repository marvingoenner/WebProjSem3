package edu.fra.uas.api_gateway.filters;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;

public class AuthFilter implements Filter {

    private static final Logger log = LoggerFactory.getLogger(AuthFilter.class);
    private final String validationUrl = "http://localhost:8082/api/users/validate-token"; // URL for token validation
    private final RestTemplate restTemplate = new RestTemplate(); // RestTemplate for HTTP requests

    @Override
    public void doFilter(jakarta.servlet.ServletRequest servletRequest,
            jakarta.servlet.ServletResponse servletResponse,
            FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        log.debug("Processing request: [{} {}]", request.getMethod(), request.getRequestURI());

        // Allow OPTIONS requests without validation
        if (HttpMethod.OPTIONS.name().equalsIgnoreCase(request.getMethod())) {
            log.debug("OPTIONS request detected, allowing without validation.");
            response.setStatus(HttpServletResponse.SC_OK);
            return;
        }

        // Allow login and register requests without validation
        if (request.getRequestURI().equals("/api/users/login")
                || request.getRequestURI().equals("/api/users/register")) {
            log.debug("Request to {} detected, bypassing authentication filter.", request.getRequestURI());
            filterChain.doFilter(request, response);
            return;
        }

        // Check for internal service headers
        String internalUserServiceHeader = request.getHeader("UserService128752819751829751285");
        String internalRecipeServiceHeader = request.getHeader("RecipeService182957918275812");

        if (internalUserServiceHeader != null || internalRecipeServiceHeader != null) {
            log.debug("Internal request detected via custom header, allowing through.");
            filterChain.doFilter(request, response);
            return;
        }

        // Check for Authorization and UserID headers
        String token = request.getHeader(HttpHeaders.AUTHORIZATION);
        String userIdHeader = request.getHeader("UserID");

        log.debug("Authorization Header: {}", token);
        log.debug("UserID Header: {}", userIdHeader);

        if (token == null || userIdHeader == null) {
            log.warn("Missing Authorization or UserID headers.");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Missing Authorization or UserID headers");
            return;
        }

        try {
            // Validate the token
            HttpHeaders headers = new HttpHeaders();
            headers.set(HttpHeaders.AUTHORIZATION, token);

            log.debug("Forwarding Authorization header: {}", headers.get(HttpHeaders.AUTHORIZATION));

            ResponseEntity<Long> validationResponse = restTemplate.exchange(
                    validationUrl,
                    HttpMethod.POST,
                    new HttpEntity<>(null, headers),
                    Long.class);

            if (!validationResponse.hasBody() || validationResponse.getBody() == null) {
                log.warn("Token validation failed: No response body from validation service.");
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid UserID or Token");
                return;
            }

            Long validatedUserId = validationResponse.getBody();
            log.debug("Validated UserID: {}", validatedUserId);

            // Check if the validated UserID matches the UserID header
            if (validatedUserId == null || !validatedUserId.toString().equals(userIdHeader)) {
                log.warn("UserID validation failed. Expected: {}, Received: {}", userIdHeader, validatedUserId);
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid UserID or Token");
                return;
            }
            response.setHeader("UserID", validatedUserId.toString());
            request.setAttribute("UserID", validatedUserId.toString());
            log.debug("Validation successful. Forwarding request.");
            filterChain.doFilter(request, response);

        } catch (Exception e) {
            log.error("Error validating token: {}", e.getMessage());
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Error validating token: " + e.getMessage());
        }
    }
}
