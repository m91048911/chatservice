package com.chat.chatserver;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class RedisConnectionTest {

    @Autowired
    StringRedisTemplate redisTemplate;

    @Test
    void 메시지_시퀀스가_순서대로_증가한다() {
        String key = "test:room:seq";
        redisTemplate.delete(key);

        Long first = redisTemplate.opsForValue().increment(key);
        Long second = redisTemplate.opsForValue().increment(key);

        assertThat(first).isEqualTo(1L);
        assertThat(second).isEqualTo(2L);
    }
}
