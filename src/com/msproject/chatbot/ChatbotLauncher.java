package com.msproject.chatbot;

import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;

import javax.swing.JButton;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.msproject.DatabaseAnalytics;
import com.msproject.DatabaseAnalyticsInterface;

public class ChatbotLauncher extends JLayeredPane{
	
	private final JPanel content;
	private JButton chatbotButton;
	private ChatbotPanel chatbotPanel;
	private ChatbotController chatbotController;
	private IntentRecognizer ir;
	private ChatbotService service;
	private DatabaseAnalyticsInterface analytics;
	private ChatbotDataInterface data;
	
	public ChatbotLauncher(JPanel content) {
		
		this.content = content;
		setLayout(null);
		
		// Connecting Chatbot Parts
		chatbotPanel = new ChatbotPanel();
		ir = new IntentRecognizer();
		analytics = new DatabaseAnalytics();
		data = new ChatbotData(analytics);
		service = new ChatbotService(ir,data);
		chatbotController = new ChatbotController(chatbotPanel, service);
		chatbotPanel.setVisible(false);
		
		// Main App Content and connecting..
        add(content, JLayeredPane.DEFAULT_LAYER);
        add(chatbotPanel, JLayeredPane.PALETTE_LAYER);
        
        // Floating chatbot button
        chatbotButton = new JButton("CHAT");

//        chatbotButton.setPreferredSize(new Dimension(55, 55));
//        chatbotButton.setBounds(1320, 630, 55, 55);

        chatbotButton.setFont(new Font("Arial", Font.BOLD, 22));
        chatbotButton.setForeground(Color.WHITE);
        chatbotButton.setBackground(new Color(35, 120, 210));

        chatbotButton.setFocusPainted(false);
        chatbotButton.setBorderPainted(false);
        chatbotButton.setOpaque(true);
        chatbotButton.setMargin(new Insets(0, 0, 0, 0));
        chatbotButton.setHorizontalAlignment(SwingConstants.CENTER);
        
        chatbotButton.putClientProperty("JButton.buttonType", "roundRect");
        
        chatbotButton.addActionListener(e -> {
        	addChatbotPanel();
        });
        add(chatbotButton, JLayeredPane.MODAL_LAYER);
        
    }
	
	private void addChatbotPanel() {
		
		boolean visible = chatbotPanel.isVisible();
		
		if(!visible) {
			chatbotPanel.setVisible(true);
		} else {
			chatbotPanel.setVisible(false);
		}
		
		revalidate();
		repaint();
		
	}

    public JButton getChatbotButton() {
        return chatbotButton;
    }

    @Override
    public void doLayout() {

        if (getComponentCount() == 0) {
            return;
        }

        // Resize existing application content
        content.setBounds(0, 0, getWidth(), getHeight());

        // Chatbot button at bottom-right
        int buttonWidth = 100;
        int buttonHeight = 40;
        int margin = 20;

        chatbotButton.setBounds(
            getWidth() - buttonWidth - margin,
            getHeight() - buttonHeight - margin,
            buttonWidth,
            buttonHeight
        );
        
        // Chatbot window dimensions
        int chatWidth = 380;
        int chatHeight = 500;

        chatbotPanel.setBounds(
            getWidth() - chatWidth - margin,
            getHeight() - chatHeight - buttonHeight - margin - 10,
            chatWidth,
            chatHeight
        );
    }

}