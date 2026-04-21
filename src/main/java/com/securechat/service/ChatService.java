package com.securechat.service;

import com.securechat.entity.Message;

import java.util.List;

public interface ChatService {
    Message saveMessage(String sender, String receiver,String encryptedContent);
    List<Message> getMessagesBetween(String user1, String user2);
}
