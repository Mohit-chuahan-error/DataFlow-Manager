package com.example.demo.service;

import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import java.util.List;
import org.springframework.core.ParameterizedTypeReference;


import com.example.demo.Pojo.AirportDetails;

@Service
public class ApiService {

    private final RestTemplate restTemplate;
    private static final String API_BASE_URL = "https://app.jetserveaviation.com/airport";

    // Inject the RestTemplate bean
    public ApiService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // --- 1. Example: Simple GET (using getForObject) ---
    public  List<AirportDetails> fetchData() {
        String url = API_BASE_URL;

        try {
            // Makes a GET request and automatically maps the JSON response
//            AirportDetails response = restTemplate.getForObject(
//                url, 
//                AirportDetails.class, 
//                resourceId // URI variable for {id}
//            );
        	
            ResponseEntity<List<AirportDetails>> response = restTemplate.exchange(
                    API_BASE_URL,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<AirportDetails>>() {}
                );
                return response.getBody();

        } catch (HttpClientErrorException e) {
            // Handle 4xx errors (e.g., 404 Not Found)
            System.err.println("API Error: " + e.getResponseBodyAsString());
            throw new RuntimeException("Failed to fetch data.", e);
        }
    }
}
