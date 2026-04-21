package com.securechat.controller;

import com.securechat.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.util.Map;

@Controller
@RequiredArgsConstructor
public class ChatWebSocketController {

    private final SimpMessagingTemplate messagingTemplate;
    private final ChatService chatService;

    @MessageMapping("/chat.send")
    public void sendMessage(@Payload Map<String, String> messagePayload, Principal principal) {
        String sender = principal.getName();
        String receiver = messagePayload.get("receiver");
        String encryptedContent = messagePayload.get("encryptedContent");

        chatService.saveMessage(sender, receiver, encryptedContent);

        messagingTemplate.convertAndSendToUser(sender, receiver, encryptedContent);

        messagingTemplate.convertAndSendToUser(
                receiver,
                "/queue/messages",
                Map.of(
                        "sender", sender,
                        "content", encryptedContent,
                        "timestamp", System.currentTimeMillis()
                )
        );
    }
}
