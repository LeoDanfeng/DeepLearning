package com.example.webflux.repos;

import com.example.webflux.entity.User;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

@Repository
public interface AccountRepo extends ReactiveCrudRepository<User,Long> {
    Mono<User> findByUsername(String username);
}
