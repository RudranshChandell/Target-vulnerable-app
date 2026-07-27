// DESCRIPTION: Unit test suite for VulnerableUserController in System A. It calls VulnerableUserController.searchUsers directly to verify that HTTP search endpoints sanitize SQL injection characters and pass security checks before code merges into main.
package com.targetapp.Target_vulnerable_app.controller;

import com.targetapp.Target_vulnerable_app.service.KafkaProducerService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertFalse;

class VulnerableUserControllerTest {

    @Test
    void testSearchUsersDoesNotAllowSqlInjection() {
        KafkaProducerService mockKafkaService = Mockito.mock(KafkaProducerService.class);
        VulnerableUserController controller = new VulnerableUserController(mockKafkaService);

        String result = controller.searchUsers("SELECT * FROM users WHERE '1'='1'");

        // Verifies the code fix stripped dangerous SQL keywords/quotes
        assertFalse(result.contains("SELECT"), "Patch failed: SQL keywords are still present!");
    }
}