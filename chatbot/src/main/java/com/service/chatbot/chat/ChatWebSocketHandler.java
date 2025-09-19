package com.service.chatbot.chat;

import java.io.IOException;

import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

public class ChatWebSocketHandler extends TextWebSocketHandler {

    @Override
    public void handleTextMessage(WebSocketSession session, TextMessage message) throws IOException {
        String userMessage = message.getPayload();
        String response = processMessage(userMessage);
        session.sendMessage(new TextMessage(response));
    }

    private String processMessage(String message) {
        if (message.toLowerCase().contains("oi")) {
            return "E aí, meu consagrado! 😎 Como posso te ajudar?";
        }
        return "Hmm... não entendi. Pode reformular?";
    }
}