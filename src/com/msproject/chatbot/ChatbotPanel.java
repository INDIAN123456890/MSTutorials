package com.msproject.chatbot;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import java.util.function.Consumer;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class ChatbotPanel extends JPanel implements ChatbotViewInterface{
	
	private JTextArea chatHistory;
	private JTextField messageInput;
	private JButton sendButton;
	private Consumer<String> messageHandler;
	
	public ChatbotPanel() {

        setLayout(new BorderLayout(8, 8));
        setPreferredSize(new Dimension(380, 500));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        // Header
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        JLabel title = new JLabel("Student Assistant");
        title.setFont(new Font("Arial", Font.BOLD, 18));

        header.add(title);

        // Chat history
        chatHistory = new JTextArea();

        chatHistory.setEditable(false);
        chatHistory.setLineWrap(true);
        chatHistory.setWrapStyleWord(true);
        chatHistory.setFont(new Font("Arial", Font.PLAIN, 14));
        chatHistory.setText(
            "Hello! I'm your Student Assistant.\n" +
            "How can I help you today?\n\n"
        );

        JScrollPane chatScroll = new JScrollPane(chatHistory);

        // Input section
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));

        messageInput = new JTextField();
        messageInput.setFont(new Font("Arial", Font.PLAIN, 14));

        sendButton = new JButton("Send");
        sendButton.setFocusPainted(false);
        sendButton.addActionListener(e -> {
        	
        	String message = messageInput.getText().trim();
            if (!message.isEmpty() && messageHandler != null) {
                messageHandler.accept(message);
            }
            
        });

        inputPanel.add(messageInput, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        // Adding sections
        add(header, BorderLayout.NORTH);
        add(chatScroll, BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);
    }

    public JTextField getMessageInput() {
        return messageInput;
    }

    public JButton getSendButton() {
        return sendButton;
    }
    
    @Override
    public void appendMessage(String sender, String message) {
    	
    	// TODO Auto-generated method stub
        chatHistory.append(sender + ": " + message + "\n\n");
        chatHistory.setCaretPosition(
            chatHistory.getDocument().getLength()
        );
    }
    
	@Override
	public void setMessageHandler(Consumer<String> handler) {
		// TODO Auto-generated method stub
		this.messageHandler = handler;
	}

	@Override
	public void clearInput() {
		// TODO Auto-generated method stub
		messageInput.setText("");
	}
	
}