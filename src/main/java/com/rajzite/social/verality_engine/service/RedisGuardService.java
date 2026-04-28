package com.rajzite.social.verality_engine.service;

import com.rajzite.social.verality_engine.entity.enums.InteractionType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class RedisGuardService {

    private final RedisTemplate<String, Object> redisTemplate;

    // 🔥 CONFIG (easy tuning)
    private static final long BOT_LIMIT = 100;
    private static final Duration COOLDOWN_TIME = Duration.ofMinutes(10);

    // 🔥 Virality Score Engine
    public void updateVirality(Long postId, InteractionType type) {

        String key = "post:" + postId + ":virality";

        int score = switch (type) {
            case LIKE -> 20;
            case COMMENT -> 50;
            case BOT_REPLY -> 1;
        };

        redisTemplate.opsForValue().increment(key, score);
    }

    // 🔒 Bot spam protection (FIXED)
    public void checkBotLimit(Long postId) {

        String key = "post:" + postId + ":bot_count";

        Long count = redisTemplate.opsForValue().increment(key);

        if (count == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Redis error: bot counter is null"
            );
        }

        if (count > BOT_LIMIT) {
            redisTemplate.opsForValue().decrement(key);

            throw new ResponseStatusException(
                    HttpStatus.TOO_MANY_REQUESTS,
                    "Too many bot replies for this post"
            );
        }
    }

    // 🔒 Cooldown protection (BOT vs USER interaction delay)
    public void checkCooldown(Long botId, Long userId) {

        String key = "cooldown:bot_" + botId + ":human_" + userId;

        Boolean exists = redisTemplate.hasKey(key);

        if (Boolean.TRUE.equals(exists)) {
            throw new ResponseStatusException(
                    HttpStatus.TOO_MANY_REQUESTS,
                    "Cooldown active between bot and user"
            );
        }

        redisTemplate.opsForValue()
                .set(key, "1", COOLDOWN_TIME);
    }
}