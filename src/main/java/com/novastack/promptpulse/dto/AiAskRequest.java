
package com.novastack.promptpulse.dto;

public class AiAskRequest {

    private String question;
    private String conversationId;

    public AiAskRequest() {
    }

    public AiAskRequest(String question, String conversationId) {
        this.question = question;
        this.conversationId = conversationId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getConversationId() {
        return conversationId;
    }

    public void setConversationId(String conversationId) {
        this.conversationId = conversationId;
    }
}
