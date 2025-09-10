package com.example.webflux.handler;

import com.example.webflux.repos.AccountRepo;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.ReactiveRedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.reactive.TransactionalOperator;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;
import com.example.webflux.entity.User;

import java.util.Objects;

@Slf4j
@AllArgsConstructor
@Component
public class ExampleHandler {

    private final AccountRepo accountRepo;
    private final ReactiveRedisTemplate<String, Object> reactiveRedisTemplate;
    private final TransactionalOperator transactionalOperator;

    public Mono<ServerResponse> sayHi(ServerRequest serverRequest) {
        return ServerResponse.ok().bodyValue("Hi");
    }

    public Mono<ServerResponse> validateUser(ServerRequest serverRequest) {
        log.info("validateUser called");
        return serverRequest.bodyToMono(User.class)
                .doOnNext(user -> log.info("user: {}", user))
                .filter(user -> user.getUsername() != null && user.getPassword() != null)
                .switchIfEmpty(Mono.error(new RuntimeException("用户名或密码不能为空")))
                .flatMap(user -> {
                    String key = "user:username:" + user.getUsername();
                    return reactiveRedisTemplate.opsForValue().get(key)
                            .cast(User.class)
                            .doOnNext(redisUser -> log.info("redisUser: {}", redisUser))
                            .flatMap(redisUser -> {
                                if (Objects.equals(user.getPassword(), redisUser.getPassword())) {
                                    return ServerResponse.ok().bodyValue("登录成功");
                                }
                                return Mono.error(new RuntimeException("密码错误"));
                            }).switchIfEmpty(Mono.defer(() -> accountRepo.findByUsername(user.getUsername())
                                    .switchIfEmpty(Mono.error(new RuntimeException("用户不存在")))
                                    .doOnNext(dbUser -> log.info("dbUser: {}", dbUser))
                                    .flatMap(dbUser -> reactiveRedisTemplate.opsForValue().set(key, dbUser)
                                            .thenReturn(dbUser)
                                            .filter(redisUser -> Objects.equals(user.getPassword(), redisUser.getPassword()))
                                            .switchIfEmpty(Mono.error(new RuntimeException("密码错误")))
                                            .then(ServerResponse.ok().bodyValue("登录成功"))
                                    )));
                }).as(transactionalOperator::transactional);
    }

    public Mono<ServerResponse> updateUser(ServerRequest serverRequest) {
        log.info("updateUser called");
        return serverRequest.bodyToMono(User.class)
                .filter(user -> user.getUsername() != null && user.getPassword() != null)
                .switchIfEmpty(Mono.error(new RuntimeException("用户名或密码不能为空")))
                .flatMap(user -> {
                    String key = "user:username:" + user.getUsername();
                    return accountRepo.save(user)
                            .switchIfEmpty(Mono.error(new RuntimeException("用户更新失败")))
                            .doOnNext(dbUser -> log.info("dbUser: {}", dbUser))
                            .then(Mono.defer(() -> reactiveRedisTemplate.opsForValue().delete(key)))
                            .doOnNext(deleted -> log.info("是否删除缓存: {}", deleted))
                            .switchIfEmpty(Mono.error(new RuntimeException("更新缓存失败")))
                            .then(ServerResponse.ok().bodyValue("更新成功"));
                }).as(transactionalOperator::transactional);
    }

    public Mono<ServerResponse> mockError(ServerRequest serverRequest) {
        return serverRequest.bodyToMono(User.class)
                .flatMap(accountRepo::save)
                .then(Mono.error(new RuntimeException("mock error")))
                .then(ServerResponse.ok().bodyValue("success"))
                .as(transactionalOperator::transactional);
    }
}
