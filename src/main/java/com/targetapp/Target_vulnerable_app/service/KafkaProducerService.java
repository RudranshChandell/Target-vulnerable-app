// DESCRIPTION: Sends HTTP traffic logs from VulnerableUserController to the Kafka broker on the "traffic-logs" topic. It receives string payloads from VulnerableUserController and publishes them so System B (ChaosShield) can read and evaluate them in real time.
package com.targetapp.Target_vulnerable_app.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendTrafficLog(String payload) {
        kafkaTemplate.send("traffic-logs", payload);
    }
}