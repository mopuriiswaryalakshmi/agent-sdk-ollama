package com.company.ai;

import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.ai.ollama.api.OllamaChatOptions;

import java.util.Objects;

public class OllamaClient {

    private final OllamaChatModel chatModel;

    public OllamaClient() {
        this("http://localhost:11434");
    }

    public OllamaClient(String baseUrl) {
        Objects.requireNonNull(baseUrl, "baseUrl");
        OllamaApi ollamaApi = OllamaApi.builder()
                .baseUrl(baseUrl)
                .build();
        this.chatModel = OllamaChatModel.builder()
                .ollamaApi(ollamaApi)
                .build();
    }

    public String generate(String model, String prompt) {
        Objects.requireNonNull(model, "model");
        Objects.requireNonNull(prompt, "prompt");

        Prompt request = new Prompt(prompt, OllamaChatOptions.builder()
                .model(model)
                .build());
        ChatResponse response = chatModel.call(request);
        return response.getResult().getOutput().getText();
    }
}