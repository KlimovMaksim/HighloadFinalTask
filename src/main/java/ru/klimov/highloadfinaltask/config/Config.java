package ru.klimov.highloadfinaltask.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import ru.klimov.highloadfinaltask.model.Metric;

@Configuration
public class Config {

    @Bean
    public RedisTemplate<String, Metric> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Metric> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new Jackson2JsonRedisSerializer<>(Metric.class));
        return template;
    }
}