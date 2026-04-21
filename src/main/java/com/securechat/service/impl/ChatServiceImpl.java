package com.securechat.service.impl;

import com.securechat.entity.Message;
import com.securechat.repository.MessageRepository;
import com.securechat.service.ChatService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ChatServiceImpl implements ChatService {

    private final MessageRepository messageRepository;

    @Override
    public Message saveMessage(String sender, String receiver, String encryptedContent) {
        Message message = Message.builder()
                .senderUsername(sender)
                .receiverUsername(receiver)
                .encryptedContent(encryptedContent)
                .build();
        return messageRepository.save(message);
    }

    @Override
    public List<Message> getMessagesBetween(String user1, String user2) {
        List<Message> sent = messageRepository.findBySenderUsernameAndReceiverUsernameOrderByTimestampAsc(user1, user2);
        List<Message> received = messageRepository.findBySenderUsernameAndReceiverUsernameOrderByTimestampAsc(user2, user1);
        sent.addAll(received);
        sent.sort((a, b)-> a.getTimestamp().compareTo(b.getTimestamp()));
        return sent;
    }
}
