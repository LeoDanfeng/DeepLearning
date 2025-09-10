package com.example.webflux.repos;

import com.example.webflux.entity.MongoUser;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface MongoUserRepository extends ReactiveMongoRepository<MongoUser, String> {

    // 自定义查询方法，根据username查询用户
    Mono<MongoUser> findByUsername(String username);

    // 根据email查询用户
    Mono<MongoUser> findByEmail(String email);

    // 检查username是否存在
    Mono<Boolean> existsByUsername(String username);

    // 根据username删除用户
    Mono<Void> deleteByUsername(String username);
}
