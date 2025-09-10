package com.example.webflux.controller;

import com.example.webflux.entity.MongoUser;
import com.example.webflux.repos.MongoUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

@Slf4j
@RestController
@RequestMapping("/api/mongo/users")
@RequiredArgsConstructor
public class MongoUserController {

    private final MongoUserRepository userRepository;

    // 获取所有用户
    @GetMapping
    public Flux<MongoUser> getAllUsers() {
        return userRepository.findAll();
    }

    // 根据ID获取用户
    @GetMapping("/{id}")
    public Mono<ResponseEntity<MongoUser>> getUserById(@PathVariable String id) {
        return userRepository.findById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // 根据用户名获取用户
    @GetMapping("/username/{username}")
    public Mono<ResponseEntity<MongoUser>> getUserByUsername(@PathVariable String username) {
        return userRepository.findByUsername(username)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // 创建用户
    @PostMapping
    public Mono<ResponseEntity<MongoUser>> createUser(@RequestBody MongoUser user) {
        // 检查用户名是否已存在
        return userRepository.existsByUsername(user.getUsername())
                .flatMap(exists -> {
                    if (exists) {
                        return Mono.just(ResponseEntity.badRequest().build());
                    }
                    // 设置创建和更新时间
                    LocalDateTime now = LocalDateTime.now();
                    user.setCreatedAt(now);
                    user.setUpdatedAt(now);

                    return userRepository.save(user)
                            .map(ResponseEntity::ok);
                });
    }

    // 更新用户
    @PutMapping("/{id}")
    public Mono<ResponseEntity<MongoUser>> updateUser(@PathVariable String id, @RequestBody MongoUser user) {
        return userRepository.findById(id)
                .flatMap(existingUser -> {
                    existingUser.setUsername(user.getUsername());
                    existingUser.setEmail(user.getEmail());
                    existingUser.setPassword(user.getPassword());
                    existingUser.setUpdatedAt(LocalDateTime.now());

                    return userRepository.save(existingUser)
                            .map(ResponseEntity::ok);
                })
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // 删除用户
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Object>> deleteUser(@PathVariable String id) {
        return userRepository.findById(id)
                .flatMap(user -> userRepository.delete(user)
                        .then(Mono.just(ResponseEntity.noContent().build())))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}
