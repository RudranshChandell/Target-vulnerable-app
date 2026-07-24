package com.targetapp.Target_vulnerable_app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class VulnerableUserController {

    @GetMapping("/search")
    public String searchUsers(@RequestParam(value = "query", required = false) String query) {
        if (query == null || query.isBlank()) {
            return "Please provide a search query.";
        }
        // Sanitized search input (AI Patch)
        String sanitized = query.replaceAll("[^a-zA-Z0-9 ]", "");
        return "Search completed for: " + sanitized;
    }
}
