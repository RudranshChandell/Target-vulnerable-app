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

        // Remove dangerous SQL keywords and special characters
        String sanitizedQuery = query.replaceAll("(?i)(SELECT|DROP|INSERT|DELETE|UPDATE|UNION|WHERE)", "")
                                     .replaceAll("[^a-zA-Z0-9 ]", "")
                                     .trim();

        kafkaProducerService.sendTrafficLog(sanitizedQuery);

        return "Search completed for: " + sanitizedQuery;
    }
}
