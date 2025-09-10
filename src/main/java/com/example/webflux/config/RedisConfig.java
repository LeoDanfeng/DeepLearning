package com.example.webflux.config;

import io.lettuce.core.ClientOptions;
import io.lettuce.core.SocketOptions;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.ReactiveRedisConnectionFactory;
import org.springframework.data.redis.connection.RedisPassword;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceClientConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;

@Slf4j
@Configuration
public class RedisConfig {

    static {
        log.info("RedisConfig loading");
    }

//    @Bean
//    public LettuceConnectionFactory lettuceConnectionFactory() {
//        log.info("reactiveRedisConnectionFactory creating");
//        RedisStandaloneConfiguration redisConfig = new RedisStandaloneConfiguration();
//        redisConfig.setHostName("redis.laria.cn");
//        redisConfig.setPort(6379);
//        redisConfig.setPassword(RedisPassword.of("redispass"));
//
//        // 可选：设置客户端选项
//        LettuceClientConfiguration clientConfig = LettuceClientConfiguration.builder()
//                .clientOptions(ClientOptions.builder()
//                        .socketOptions(SocketOptions.builder()
//                                .connectTimeout(Duration.ofSeconds(10))
//                                .build())
//                        .build())
//                .build();
//
//        // 返回 Reactive 连接工厂
//        return new LettuceConnectionFactory(redisConfig, clientConfig);
//    }

    @Bean
    public ReactiveRedisTemplate<String, Object> reactiveRedisTemplate(LettuceConnectionFactory lettuceConnectionFactory) {
        log.info("reactiveRedisTemplate creating");
        RedisSerializationContext<String, Object> context = RedisSerializationContext
                .<String, Object>newSerializationContext()
                .key(new StringRedisSerializer())
                .value(new GenericJackson2JsonRedisSerializer()) // JSON 序列化
                .hashKey(new StringRedisSerializer())
                .hashValue(new GenericJackson2JsonRedisSerializer())
                .build();
        return new ReactiveRedisTemplate<>(lettuceConnectionFactory, context);
    }
}