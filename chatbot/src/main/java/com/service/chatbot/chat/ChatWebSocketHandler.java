package com.service.chatbot.chat;

import java.io.IOException;

import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.service.chatbot.model.ChatMessage;

public class ChatWebSocketHandler extends TextWebSocketHandler {

	@Override
	public void handleTextMessage(WebSocketSession session, TextMessage message) throws IOException {
	    ObjectMapper mapper = new ObjectMapper();
	    ChatMessage chatMessage = mapper.readValue(message.getPayload(), ChatMessage.class);

	    String resposta = processarMensagem(chatMessage);
	    session.sendMessage(new TextMessage(resposta));
	}

	private String processarMensagem(ChatMessage msg) {
	    switch (msg.getTipo().toLowerCase()) {
	        case "estudante":
	            return "Olá estudante!  Como posso te ajudar?";
	        case "empresa":
	            return "Bem-vinda, empresa!  Em que posso colaborar?";
	        case "adm":
	            return "Olá administrador!  Deseja ver os relatórios?";
	        default:
	            return "Olá! Qual é o seu perfil: estudante, empresa ou ADM?";
	    }
	}
}