package com.example.ai_assistant.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiChatService {
    private final ChatClient chatClient;

    public AiChatService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    public String generateResponse(String message) {
        try {
            return chatClient.prompt().user(message).call().content();
        } catch (Exception e) {
            System.out.printf("ERROR ===========" + e);
            return message;
        }

    }

}
