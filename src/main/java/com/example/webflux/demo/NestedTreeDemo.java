package com.example.webflux.demo;

import com.example.webflux.persistence.MongoDbTree;
import com.example.webflux.persistence.NestedRedBlackTreeMongoDbUtils;
import com.example.webflux.repos.ReactiveMongoDbTreeRepository;
import struct.map.RBTree;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.util.concurrent.CountDownLatch;

/**
 * 嵌套结构红黑树存储和加载演示类
 * 用于演示如何使用NestedRedBlackTreeMongoDbUtils来存储和加载嵌套结构的红黑树
 */
@Component
public class NestedTreeDemo {

    private static final Logger logger = LoggerFactory.getLogger(NestedTreeDemo.class);
    private static final String DEMO_TREE_NAME = "demoNestedTree";

    private final ReactiveMongoDbTreeRepository treeRepository;

    @Autowired
    public NestedTreeDemo(ReactiveMongoDbTreeRepository treeRepository) {
        this.treeRepository = treeRepository;
    }

    /**
     * 运行嵌套结构红黑树演示
     */
    public void runDemo() {
        logger.info("开始嵌套结构红黑树演示...");

        // 创建嵌套结构工具类实例
        NestedRedBlackTreeMongoDbUtils<Integer, String> nestedTreeUtils =
                new NestedRedBlackTreeMongoDbUtils<>(Integer.class, String.class, treeRepository);

        // 创建演示树
        RBTree<Integer, String> demoTree = createDemoTree();
        logger.info("创建的演示树大小: {}", demoTree.size());
        logger.info("演示树内容: {}", demoTree);

        // 保存为嵌套结构
        CountDownLatch saveLatch = new CountDownLatch(1);
        saveTreeAsNestedStructure(nestedTreeUtils, demoTree, DEMO_TREE_NAME)
                .subscribeOn(Schedulers.boundedElastic())
                .subscribe(
                        treeId -> {
                            logger.info("嵌套结构树保存成功，ID: {}", treeId);
                            saveLatch.countDown();
                        },
                        error -> {
                            logger.error("嵌套结构树保存失败: {}", error.getMessage());
                            saveLatch.countDown();
                        }
                );

        try {
            saveLatch.await();
            logger.info("保存完成，开始加载嵌套结构树...");

            // 加载嵌套结构树
            CountDownLatch loadLatch = new CountDownLatch(1);
            loadTreeByNestedStructure(nestedTreeUtils, DEMO_TREE_NAME)
                    .subscribeOn(Schedulers.boundedElastic())
                    .subscribe(
                            loadedTree -> {
                                logger.info("isRBTree: {}", loadedTree.isRBTree());
                                logger.info("嵌套结构树加载成功，大小: {}", loadedTree.size());
                                logger.info("加载的树内容: {}", loadedTree);
                                loadLatch.countDown();
                            },
                            error -> {
                                logger.error("嵌套结构树加载失败: {}", error.getMessage());
                                loadLatch.countDown();
                            }
                    );
            loadLatch.await();

            // 验证树是否保存到MongoDB
            findTreeByName(treeRepository, DEMO_TREE_NAME)
                    .subscribeOn(Schedulers.boundedElastic())
                    .subscribe(
                            tree -> {
                                logger.info("MongoDB中找到的嵌套结构树名称: {}, 大小: {}",
                                        tree.getName(), tree.getSize());
                                logger.info("嵌套结构演示完成！");
                            },
                            error -> logger.error("在MongoDB中未找到嵌套结构树: {}", error.getMessage())
                    );
        } catch (InterruptedException e) {
            logger.error("演示过程被中断: {}", e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    /**
     * 创建演示用的红黑树
     */
    private RBTree<Integer, String> createDemoTree() {
        RBTree<Integer, String> tree = new RBTree<>();
        // 添加一些示例数据
        tree.put(10, "Value-10");
        tree.put(5, "Value-5");
        tree.put(15, "Value-15");
        tree.put(3, "Value-3");
        tree.put(7, "Value-7");
        tree.put(13, "Value-13");
        tree.put(18, "Value-18");
        return tree;
    }

    /**
     * 使用嵌套结构保存树到MongoDB
     */
    private Mono<String> saveTreeAsNestedStructure(
            NestedRedBlackTreeMongoDbUtils<Integer, String> nestedTreeUtils,
            RBTree<Integer, String> tree,
            String treeName) {
        return nestedTreeUtils.saveTreeAsNestedStructureToMongoDb(tree, treeName);
    }

    /**
     * 从MongoDB加载嵌套结构的树
     */
    private Mono<RBTree<Integer, String>> loadTreeByNestedStructure(
            NestedRedBlackTreeMongoDbUtils<Integer, String> nestedTreeUtils,
            String treeName) {
        return nestedTreeUtils.loadTreeFromNestedStructure(treeName);
    }

    /**
     * 通过名称查找MongoDB中的树
     */
    private Mono<MongoDbTree> findTreeByName(
            ReactiveMongoDbTreeRepository treeRepository,
            String treeName) {
        return treeRepository.findByName(treeName);
    }
}