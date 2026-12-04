package com.chat.chatserver.persistence;

import com.chat.chatserver.domain.ChatRoomMember;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "chat_room_members")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ChatRoomMemberEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long roomId;

    private Long userId;

    private Long lastReadSeq;

    private Instant joinedAt;

    public static ChatRoomMemberEntity from(ChatRoomMember chatRoomMember) {
        ChatRoomMemberEntity entity = new ChatRoomMemberEntity();
        entity.roomId = chatRoomMember.roomId();
        entity.userId = chatRoomMember.userId();
        entity.lastReadSeq = chatRoomMember.lastReadSeq();
        entity.joinedAt = chatRoomMember.joinedAt();
        return entity;
    }

    public ChatRoomMember toDomain() {
        return new ChatRoomMember(roomId, userId, lastReadSeq, joinedAt);
    }
}
