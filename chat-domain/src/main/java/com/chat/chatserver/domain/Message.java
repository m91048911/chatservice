package com.chat.chatserver.domain;

import java.time.Instant;
import java.util.UUID;

public record Message(
        Long roomId, // 방번호
        Long sequence, // 방안의 순번
        Long senderId, // 메시지를 보낸유저
        String content, // 메시지 내용
        UUID clientMessageId, // 클라이언트 id
        Instant createdAt // 생성시간
) {
    public Message {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("메시지 내용이 비어있습니다");
        }
        if (content.length() > 1000) {
            throw new IllegalArgumentException("메시지는 1000자를 넘을 수 없습니다.");
        }
    }
}
