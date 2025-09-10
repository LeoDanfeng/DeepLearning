package com.example.webflux.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
public class FluxDemoController {

    @GetMapping("helloWorld")
    public Mono<String> helloWorld() {
        return Mono.just("helloWorld"); // 返回多条数据流
    }

    @GetMapping("helloWorld/multi-language")
    public Flux<String> helloWorld1() {
        return Flux.just("helloWorld","世界你好"); // 返回多条数据流
    }
}
