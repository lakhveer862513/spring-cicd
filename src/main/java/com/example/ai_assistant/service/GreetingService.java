package com.example.ai_assistant.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {
    public String getGreeting(String name) {
        return "Hello " + name + "! Welcome to Spring Boot AI.";
    }
}
