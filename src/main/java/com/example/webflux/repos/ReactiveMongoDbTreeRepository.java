package com.example.webflux.repos;

import com.example.webflux.persistence.MongoDbTree;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * 嵌套结构红黑树的响应式MongoDB仓库接口
 * 用于操作MongoDbTree文档，支持嵌套结构的树存储和查询
 */
@Repository
public interface ReactiveMongoDbTreeRepository extends ReactiveMongoRepository<MongoDbTree, String> {

    /**
     * 根据树名称查找树
     * @param name 树的名称
     * @return 匹配的树文档，如果不存在则返回空
     */
    Mono<MongoDbTree> findByName(String name);

    /**
     * 根据树名称删除树
     * @param name 树的名称
     * @return 删除操作的结果
     */
    Mono<Void> deleteByName(String name);
    
    /**
     * 查找包含特定key节点的所有树
     * 使用MongoDB的$function操作符递归搜索嵌套的树结构
     * 
     * @param key 要搜索的节点key
     * @return 包含指定key节点的所有树
     */
    @Query("{ $expr: { $function: " +
            "{ body: 'function(rootNode) { " +
            "function searchNode(node) { " +
            "if (!node) return false; " +
            "if (node.key == ?0) return true; " +
            "return searchNode(node.leftChild) || searchNode(node.rightChild); " +
            "} " +
            "return searchNode(rootNode); }', " +
            "args: ['$rootNode'], " +
            "lang: 'js' " +
            "}" +
            "}}")
    Flux<MongoDbTree> findByNodeKey(String key);
}