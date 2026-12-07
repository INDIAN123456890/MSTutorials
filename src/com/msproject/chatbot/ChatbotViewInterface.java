package com.msproject.chatbot;

import java.util.function.Consumer;

public interface ChatbotViewInterface {
	
	public void appendMessage(String sender, String message);
    public void setMessageHandler(Consumer<String> handler);
    public void clearInput();
    
}
