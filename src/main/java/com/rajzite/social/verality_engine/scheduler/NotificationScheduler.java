package com.rajzite.social.verality_engine.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
@EnableScheduling
public class NotificationScheduler {

    private final RedisTemplate<String, Object> redisTemplate;

    @Scheduled(fixedRate = 300000) // 5 minutes
    public void sweepNotifications() {

        Set<String> keys = redisTemplate.keys("user:*:pending_notifs");

        if (keys == null || keys.isEmpty()) return;

        for (String key : keys) {

            List<Object> messages =
                    redisTemplate.opsForList().range(key, 0, -1);

            if (messages == null || messages.isEmpty()) continue;

            int count = messages.size();

            // 🧠 Extract first message (optional improvement)
            String firstMsg = messages.get(0).toString();

            System.out.println(
                    "Summarized Push Notification: " +
                            firstMsg + " and " + (count - 1) + " others."
            );

            // 🧹 Clear queue
            redisTemplate.delete(key);
        }
    }
}
