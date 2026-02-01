package com.example.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @KafkaListener(topics = "T-log", groupId = "kafka-demo-group")
    public void consume(String message) {
        System.out.println("Consumed message: " + message);
    }
}
