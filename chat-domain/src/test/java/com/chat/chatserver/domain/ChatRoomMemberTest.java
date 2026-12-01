package com.chat.chatserver.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class ChatRoomMemberTest {

    @Test
    void 읽은위치는_NULL이_아니거나_0_이상이어야한다(){
        assertThatThrownBy(() -> new ChatRoomMember(1L,1L,-1L, Instant.now()))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new ChatRoomMember(1L,1L,null, Instant.now()))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 큰_순번을_읽으면_읽은_위치가_갱신된다(){
        ChatRoomMember chatRoomMember = new ChatRoomMember(1L,1L,1L, Instant.now());
        ChatRoomMember updated = chatRoomMember.readUpTo(5L);

        assertThat(chatRoomMember.lastReadSeq()).isEqualTo(1L);
        assertThat(updated.lastReadSeq()).isEqualTo(5L);
    }

    @Test
    void 더_작은순번이나_같은순번이면_갱신되지않는다(){
        ChatRoomMember chatRoomMember = new ChatRoomMember(1L,1L,5L, Instant.now());

        assertThat(chatRoomMember.readUpTo(1L)).isSameAs(chatRoomMember);
        assertThat(chatRoomMember.readUpTo(5L)).isSameAs(chatRoomMember);
    }
}
