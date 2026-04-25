package com.example.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class BorrowingService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendEvent() {
        String event = "{\"event\":\"BookBorrowed\",\"userId\":\"U1\",\"bookId\":\"B1\"}";
        kafkaTemplate.send("library-topic", event);
    }
}