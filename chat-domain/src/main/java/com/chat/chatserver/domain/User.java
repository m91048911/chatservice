package com.chat.chatserver.domain;

import java.time.Instant;

public record User (
        Long id, // 유저의 고유 id
        String name, // 유저 이름
        Instant createdAt // 생성 시간
) {

    public User {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("유저이름이 비어있습니다");
        }
        if (name.length() > 20) {
            throw new IllegalArgumentException("유저명은 20자를 넘을 수 없습니다");
        }
    }
}
