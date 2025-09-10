package com.example.webflux;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

@Slf4j
@RestController
@SpringBootApplication
public class WebApp implements InitializingBean, DisposableBean {

    @PostConstruct
    public void postConstruct() {
        log.info("WebApp.postConstruct()");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        log.info("WebApp.afterPropertiesSet()");
    }

    @PreDestroy
    public void preDestroy() {
        log.info("WebApp.preDestroy()");
    }

    @Override
    public void destroy() {
        log.info("WebApp.destroy()");
    }

    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(WebApp.class, args);
    }

}
