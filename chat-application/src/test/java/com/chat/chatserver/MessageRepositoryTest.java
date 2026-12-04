package com.chat.chatserver;

import com.chat.chatserver.domain.Message;
import com.chat.chatserver.domain.MessageRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;


@SpringBootTest
public class MessageRepositoryTest {

    @Autowired
    MessageRepository messageRepository;

    @Test
    void 지정한_순번_이후의_메시지를_순서대로_조회한다() {
        long roomId = System.nanoTime();
        for (long seq = 1; seq <= 5; seq++) {
            messageRepository.save(new Message(
                    roomId, seq, 1L, "메시지" + seq, UUID.randomUUID(), Instant.now()));
        }

        List<Message> result = messageRepository.findAfter(roomId, 2L, 10);

        assertThat(result).extracting(Message::sequence).containsExactly(3L, 4L, 5L);
    }
}
