package edu.fra.uas.api_gateway.filters;

import jakarta.servlet.Filter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class FilterConfig {

    @Autowired
    private CorsFilter corsFilter; // Autowire the CorsFilter bean

    @Bean
    public Filter authFilter() {
        return new AuthFilter(); // Register the AuthFilter bean
    }

    @Bean
    public Filter loggingFilter() {
        return (request, response, chain) -> {
            System.out.println("Incoming request: " + request); // Log incoming request
            chain.doFilter(request, response); // Continue the filter chain
            System.out.println("Outgoing response: " + response); // Log outgoing response
        };
    }

    @Bean
    public Filter corsFilterRegistration() {
        return corsFilter; // Register the CORS filter using @Autowired
    }
}