package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Pojo.AirportDetails;
import com.example.demo.service.ApiService;

@RestController // Marks this class as a request handler
@RequestMapping("/api") // Defines the base URL path for all methods in this controller
public class AirportController {

	@Autowired
    private ApiService apiService;

    // Dependency Injection: Spring automatically provides the ApiService instance

    /**
     * Endpoint to fetch airport details by ID from the external API.
     * * Handles GET requests to: /api/airports/{resourceId}
     * Example: http://localhost:8080/api/airports/BHO
     */
    @GetMapping("/airports")
    public ResponseEntity<List<AirportDetails>> getAirportDetails() {
        
        try {
            // 1. Delegate the task to the Service layer
            // Note: The service uses RestTemplate to call the third-party API
            List<AirportDetails> airportList =  apiService.fetchData();

            // 2. Return the result with an HTTP 200 OK status
            return ResponseEntity.ok(airportList);

        } catch (RuntimeException e) {
            // Handle exceptions (like 404s or 500s passed up from the RestTemplate call)
            // You might want more specific exception handling here.
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY).build();
        
}
    }
}
