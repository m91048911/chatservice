package com.chat.chatserver.persistence;

import com.chat.chatserver.domain.Message;
import com.chat.chatserver.domain.MessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Limit;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class MessageRepositoryAdapter implements MessageRepository {
    private final MessageJpaRepository jpaRepository;

    @Override
    public Message save(Message message) {
        return jpaRepository.save(MessageEntity.from(message)).toDomain();
    }

    @Override
    public List<Message> findAfter(Long roomId, Long afterSeq, int limit) {
        return jpaRepository
                .findByRoomIdAndSequenceGreaterThanOrderBySequenceAsc(roomId, afterSeq, Limit.of(limit))
                .stream()
                .map(MessageEntity::toDomain)
                .toList();
    }
}
