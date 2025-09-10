package com.example.webflux.config;

import com.example.webflux.handler.ExampleHandler;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.web.WebProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Slf4j
@Configuration
@AllArgsConstructor
public class RouterConfig {

    private final ExampleHandler exampleHandler;
    @Bean
    public RouterFunction<ServerResponse> exampleRouter() {
        return RouterFunctions.route()
                .path("/example", builder -> builder
                        .GET("/hi", exampleHandler::sayHi)
                        .POST("/validate", exampleHandler::validateUser)
                        .POST("/updateUser", exampleHandler::updateUser)
                        .POST("/mockError",exampleHandler::mockError)
                ).build();
    }

    @Bean
    public WebProperties.Resources routerFunction() {
        return new WebProperties.Resources();
    }


}
