package com.myservice.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * This class acts as the Microservice's public interface (REST API).
 * It handles incoming HTTP requests and returns a response.
 */
@RestController // 1. Defines this class as a Spring Bean that handles REST requests.
public class UserController {

    private static final String template = "Hello, %s!";

    // 2. Maps HTTP GET requests to the path /greeting.
    // This is your first API endpoint.
    @GetMapping("/greeting")
    public String greet(@RequestParam(value = "name", defaultValue = "World") String name) {
        // 3. The @RequestParam reads an optional 'name' parameter from the URL.
        // If no 'name' is provided (e.g., http://localhost:8080/greeting), 
        // it defaults to "World".
        
        return String.format(template, name);
    }
}