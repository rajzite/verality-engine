package com.rajzite.social.verality_engine.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean(name = "redisTemplate")
    public RedisTemplate<String, Object> redisTemplate(
            RedisConnectionFactory factory
    ) {

        RedisTemplate<String, Object> template = new RedisTemplate<>();

        // 🔌 connect Redis
        template.setConnectionFactory(factory);

        // =========================
        // 🔥 FORCE STRING SERIALIZATION (KEY FIX)
        // =========================
        StringRedisSerializer stringSerializer = new StringRedisSerializer();

        // Keys (VERY IMPORTANT)
        template.setKeySerializer(stringSerializer);
        template.setHashKeySerializer(stringSerializer);

        // Values (for your counters, cooldowns, flags)
        template.setValueSerializer(stringSerializer);
        template.setHashValueSerializer(stringSerializer);

        // Apply serializers globally
        template.setDefaultSerializer(stringSerializer);

        template.afterPropertiesSet();

        return template;
    }
}