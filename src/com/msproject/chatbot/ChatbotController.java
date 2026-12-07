package com.msproject.chatbot;

public class ChatbotController {

	private final ChatbotViewInterface view;
	private final ChatbotService service;
    
    public ChatbotController(ChatbotViewInterface view,ChatbotService service) {

        this.view = view;
        this.service = service;
        view.setMessageHandler(this::handleMessage);
    }

    private void handleMessage(String message) {

        view.appendMessage("You", message);
        view.clearInput();
        
//        view.appendMessage("Assistant", "I received your message! I'm still learning.");
        ChatbotResponse response = service.processMessage(message);
        view.appendMessage("Assistant", response.getMessage());
        
    }
}