package com.msproject.chatbot;

public class ChatbotResponse {

    private String message;
    private boolean successful;

    public ChatbotResponse(String message, boolean successful) {
        this.message = message;
        this.successful = successful;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSuccessful() {
        return successful;
    }

}