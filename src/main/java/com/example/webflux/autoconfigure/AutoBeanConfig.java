package com.example.webflux.autoconfigure;

import com.example.webflux.entity.A;
import com.example.webflux.entity.B;
import com.example.webflux.entity.C;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AutoBeanConfig {
//    @Bean
    public A a() {
        return new A();
    }
    @Bean
    public B b() {
        return new B();
    }
    @ConditionalOnBean({A.class, B.class})
    @Bean("c")
    public C c() {
        return new C();
    }
}
