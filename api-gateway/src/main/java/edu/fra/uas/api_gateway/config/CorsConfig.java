package edu.fra.uas.api_gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.addAllowedOrigin("http://localhost:4200"); // Allows Angular (or other allowed origins)
        config.addAllowedHeader("*"); // Allows all headers (e.g., Content-Type, Authorization)
        config.addAllowedMethod("*"); // Allows all HTTP methods (GET, POST, PUT, DELETE, etc.)
        config.setAllowCredentials(true); // Allows sending cookies or other credentials
        config.addExposedHeader("Authorization"); // Exposes Authorization header
        config.addExposedHeader("UserID"); // Exposes UserID header

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config); // Applies CORS rules globally

        return new CorsFilter(source);
    }
}