package com.example.webflux.filter;

import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

//@Component
public class RequestFilter implements WebFilter {

    private final int roleIndex = 5;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        return validatePermission(exchange)
                .flatMap(permission -> {
                    if (!permission) {
                        return Mono.error(new RuntimeException("Permission denied"));
                    }
                    return chain.filter(exchange);
                });
    }

    protected Mono<Boolean> validatePermission(ServerWebExchange exchange) {
        String username = exchange.getRequest().getQueryParams().getFirst("username");
        String password = exchange.getRequest().getQueryParams().getFirst("password");
        return Mono.just(true);
    }

}
