package com.chat.chatserver.domain;


import java.time.Instant;

public record ChatRoomMember (
        Long roomId,
        Long userId,
        Long lastReadSeq,
        Instant joinedAt
){

    public ChatRoomMember {
        if (lastReadSeq == null || lastReadSeq < 0L) {
            throw new IllegalArgumentException("읽은 위치는 0 이상이어야 합니다");
        }
    }

    public ChatRoomMember readUpTo(long seq) {
        if (seq <= lastReadSeq) {
            return this;
        }
        return new ChatRoomMember(roomId, userId, seq, joinedAt);
    }
}
