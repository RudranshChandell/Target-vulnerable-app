// DESCRIPTION: Main entry point for System A (Target App). It boots up the Spring Boot server on port 8081. It takes no class inputs directly, but initializes the web container so VulnerableUserController can listen for HTTP requests.
package com.targetapp.Target_vulnerable_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TargetVulnerableAppApplication {
	public static void main(String[] args) {
		SpringApplication.run(TargetVulnerableAppApplication.class, args);
	}
}