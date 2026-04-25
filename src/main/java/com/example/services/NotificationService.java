package com.example.services;


import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @KafkaListener(topics = "library-topic", groupId = "group1")
    public void receive(String message) {
        System.out.println("Received: " + message);
    }
}