
package com.novastack.promptpulse.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.novastack.promptpulse.dto.AiAskRequest;
import com.novastack.promptpulse.dto.AiAskResponse;
import com.novastack.promptpulse.service.AiAssistantService;

import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiAssistantService aiAssistantService;

    public AiController(AiAssistantService aiAssistantService) {
        this.aiAssistantService = aiAssistantService;
    }

    // Endpoint classique : réponse complète
    @PostMapping("/ask")
    public ResponseEntity<AiAskResponse> ask(
            @RequestBody AiAskRequest request) {

        if (request.getQuestion() == null
                || request.getQuestion().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        if (request.getConversationId() == null
                || request.getConversationId().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        String answer = aiAssistantService.ask(
                request.getQuestion(),
                request.getConversationId()
        );

        AiAskResponse response = new AiAskResponse(answer);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    // Endpoint Streaming SSE : réponse progressive
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(
            @RequestParam String question,
            @RequestParam String conversationId) {

        return aiAssistantService.stream(question, conversationId);
    }
}
