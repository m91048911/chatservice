package com.chat.chatserver.domain;

import java.util.List;

public interface MessageRepository {

    Message save(Message message);

    List<Message> findAfter(Long roomId, Long afterSeq, int limit);
}
