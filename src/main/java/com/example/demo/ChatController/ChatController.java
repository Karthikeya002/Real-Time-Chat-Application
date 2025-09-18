package com.example.demo.ChatController;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessageSendingOperations;
import org.springframework.stereotype.Controller;

import com.example.demo.model.ChatMessage;

@Controller
public class ChatController {

    @Autowired
    private SimpMessageSendingOperations messagingTemplate;

    @MessageMapping("/sendMessage")
    public void sendMessage(@Payload ChatMessage chatMessage, SimpMessageHeaderAccessor headerAccessor) {
        // If it's a JOIN message, add the user to the WebSocket session
        if (ChatMessage.MessageType.JOIN.equals(chatMessage.getType())) {
            // Set the username in the session attributes
            headerAccessor.getSessionAttributes().put("username", chatMessage.getSender());
        }

        // Broadcast the message to everyone subscribed to /topic/messages
        messagingTemplate.convertAndSend("/topic/messages", chatMessage);
    }
}

