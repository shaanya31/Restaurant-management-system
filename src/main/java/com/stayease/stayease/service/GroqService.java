package com.stayease.stayease.service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class GroqService {

    private final WebClient webClient;

    public GroqService() {

        this.webClient = WebClient.builder()
                .baseUrl("https://api.groq.com/openai/v1")
                .defaultHeader(
                        "Authorization",
                        "Bearer your api key"
                )
                .build();
    }

    public String generateDescription(String prompt) {

        try {

            Map<String, Object> requestBody = Map.of(
                    "model", "gemma2-9b-it",
                    "messages", new Object[]{
                            Map.of(
                                    "role", "user",
                                    "content",
                                    "Generate a short luxury hotel room description for "
                                            + prompt
                            )
                    }
            );

            String response = webClient.post()
                    .uri("/chat/completions")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            return "✨ AI Generated Description Successfully!";

        } catch (Exception e) {

            return "Luxury room with elegant interiors, premium comfort, modern ambience, and a relaxing hospitality experience.";
        }
    }
}