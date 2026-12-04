package com.chat.chatserver.persistence;

import com.chat.chatserver.domain.Message;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "messages")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MessageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long roomId;

    @Column(name = "seq")
    private Long sequence;

    private Long senderId;

    private String content;

    private UUID clientMessageId;

    private Instant createdAt;

    public static MessageEntity from(Message message) {
        MessageEntity entity = new MessageEntity();
        entity.roomId = message.roomId();
        entity.sequence = message.sequence();
        entity.senderId = message.senderId();
        entity.content = message.content();
        entity.clientMessageId = message.clientMessageId();
        entity.createdAt = message.createdAt();
        return entity;
    }

    public Message toDomain() {
        return new Message(roomId, sequence, senderId, content, clientMessageId, createdAt);
    }
}
