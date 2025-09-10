package com.example.webflux.repos;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import com.example.webflux.persistence.MongoDbTreeInfo;
import reactor.core.publisher.Mono;

@Repository
public interface ReactiveMongoDbTreeInfoRepository extends ReactiveMongoRepository<MongoDbTreeInfo, String> {
    Mono<MongoDbTreeInfo> findByName(String name);
}
