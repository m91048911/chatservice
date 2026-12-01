package com.chat.chatserver.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class UserTest {

    @Test
    void 정상적인_이름이면_생성된다() {
        User user = new User(null, "철수", Instant.now());
        assertThat(user.name()).isEqualTo("철수");
    }

    @Test
    void 이름이_20자를_넘으면_예외가_발생한다() {
        String longName = "a".repeat(21);
        assertThatThrownBy(() -> new User(null, longName, Instant.now()))
                .isInstanceOf(IllegalArgumentException.class);
    }
}