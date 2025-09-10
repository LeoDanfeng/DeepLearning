package com.example.webflux.repos;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import com.example.webflux.persistence.MongoDbTreeNode;

@Repository
public interface ReactiveMongoDbTreeNodeRepository extends ReactiveMongoRepository<MongoDbTreeNode, String> {
    Flux<MongoDbTreeNode> findByTreeId(String treeId);
}
