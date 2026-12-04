package com.chat.chatserver.persistence;

import org.springframework.data.domain.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageJpaRepository extends JpaRepository<MessageEntity, Long> {
    List<MessageEntity> findByRoomIdAndSequenceGreaterThanOrderBySequenceAsc(Long roomId, Long sequence, Limit limit);
}
