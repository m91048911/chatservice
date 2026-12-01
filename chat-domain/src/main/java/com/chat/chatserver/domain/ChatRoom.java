package com.chat.chatserver.domain;

import java.time.Instant;

public record ChatRoom (
        Long roomId, // 방 번호
        String roomName, // 방 이름
        Instant createdAt // 생성 시간
) {

    public ChatRoom {
        if (roomName == null || roomName.isBlank()) {
            throw new IllegalArgumentException("방이름이 비어있습니다");
        }
        if (roomName.length() < 1000) {
            throw new IllegalArgumentException("방이름은 1000자를 넘을 수  없습니다");
        }
    }

}
