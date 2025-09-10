package com.example.webflux.autoconfigure;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnClass(name = {"com.example.webflux.entity.A", "com.example.webflux.entity.B"})
@ConditionalOnProperty(name = "boot.auto", havingValue = "true")
public class BootAutoConfiguration {
    @Bean
    public String bootAuto() {
        return "bootAuto";
    }
}
