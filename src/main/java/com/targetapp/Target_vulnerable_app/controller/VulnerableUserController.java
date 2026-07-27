// DESCRIPTION: Handles user search HTTP requests in System A. It receives query string parameters from callers, forwards the payload to KafkaProducerService for real-time security inspection by System B, and returns search result strings to the user.
package com.targetapp.Target_vulnerable_app.controller;

import com.targetapp.Target_vulnerable_app.service.KafkaProducerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class VulnerableUserController {

    private final KafkaProducerService kafkaProducerService;

    public VulnerableUserController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @GetMapping("/search")
    public String searchUsers(@RequestParam(value = "query", required = false) String query) {
        if (query == null || query.isBlank()) {
            return "Please provide a search query.";
        }

        // Stream the incoming input to Kafka for ChaosShield analysis
        kafkaProducerService.sendTrafficLog(query);

        return "Search completed for: " + query;
    }
}