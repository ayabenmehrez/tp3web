
package com.novastack.promptpulse.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;

import reactor.core.publisher.Flux;

@Service
public class AiAssistantService {

    private final ChatClient chatClient;

    public AiAssistantService(
            ChatClient.Builder chatClientBuilder,
            SessionService sessionService,
            SyncMcpToolCallbackProvider mcpTools) {

        this.chatClient = chatClientBuilder
                .defaultSystem("""
                    You are the PromptPulse assistant.

                    Answer users clearly and helpfully.

                    You can use MCP tools to retrieve real information
                    about engineers and their monthly token usage.

                    Never invent database information, token usage figures,
                    quotas, or engineer information.

                    If you do not have access to the required data,
                    clearly say that you do not know.
                    """)
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService).build()
                )
                .defaultTools(mcpTools)
                .build();
    }

    // Réponse complète
    public String ask(String question, String conversationId) {

        return chatClient.prompt()
                .user(question)
                .advisors(SessionAdvisors.session(conversationId))
                .call()
                .content();
    }

    // Réponse progressive (Streaming SSE)
    public Flux<String> stream(
            String question,
            String conversationId) {

        return chatClient.prompt()
                .user(question)
                .advisors(SessionAdvisors.session(conversationId))
                .stream()
                .content();
    }
}
