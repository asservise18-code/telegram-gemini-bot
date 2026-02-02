package com.example.bot;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    public String ask(String question) {
        try {
            Client client = Client.builder()
                    .apiKey(apiKey)
                    .build();

            // ✅ АКТУАЛЬНАЯ модель 2026
            GenerateContentResponse response = client.models
                    .generateContent("gemini-2.5-flash",
                            "Коротко ответь: " + question,  // ✅ Просим кратко
                            null);

            return response.text();

        } catch (Exception e) {
            return "🤖 AI не отвечает: " + e.getMessage();
        }
    }
}
