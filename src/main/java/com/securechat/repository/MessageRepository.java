package com.securechat.repository;

import com.securechat.entity.Message;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepository extends JpaRepository<Message, Long> {

    List<Message> findBySenderUsernameAndReceiverUsernameOrderByTimestampAsc(
            String senderUsername, String receiverUsername
    );
    List<Message> findByReceiverUsernameOrderByTimestampAsc(
            String receiverUsername
    );
}
