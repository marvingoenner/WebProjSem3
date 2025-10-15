package edu.fra.uas.graphql_service.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import edu.fra.uas.graphql_service.dto.UserDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

@Service
public class UserService {

    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    private final String USER_SERVICE_URL = "http://localhost:8080/api/users";
    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Retrieves all users.
     * @return List of UserDTO objects.
     */
    public List<UserDTO> getAllUsers() {
        String url = USER_SERVICE_URL;

        HttpHeaders headers = new HttpHeaders();
        headers.set("UserService128752819751829751285", "true");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        log.debug("Sending request to URL: {}", url);
        ResponseEntity<UserDTO[]> response = restTemplate.exchange(
            url,
            HttpMethod.GET,
            entity,
            UserDTO[].class
        );

        log.debug("Received response with status: {}", response.getStatusCode());
        return Arrays.asList(response.getBody());
    }

    /**
     * Retrieves a user by their ID.
     * @return UserDTO object.
     */
    public UserDTO getUserById(Long id) {
        String url = USER_SERVICE_URL + "/" + id;

        HttpHeaders headers = new HttpHeaders();
        headers.set("UserService128752819751829751285", "true");

        HttpEntity<String> entity = new HttpEntity<>(headers);

        log.debug("Sending request to URL: {}", url);
        ResponseEntity<UserDTO> response = restTemplate.exchange(
            url,
            HttpMethod.GET,
            entity,
            UserDTO.class
        );

        log.debug("Received response with status: {}", response.getStatusCode());
        return response.getBody();
    }
}
