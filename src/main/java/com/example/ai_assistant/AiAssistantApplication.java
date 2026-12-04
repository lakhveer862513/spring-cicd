package com.example.ai_assistant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class AiAssistantApplication {

	public static void main(String[] args) {
		SpringApplication.run(AiAssistantApplication.class, args);
	}

}
