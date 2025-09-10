package com.example.webflux.controller;

import com.example.webflux.demo.NestedTreeDemo;
import com.example.webflux.persistence.MongoDbTree;
import com.example.webflux.persistence.NestedRedBlackTreeMongoDbUtils;
import com.example.webflux.repos.ReactiveMongoDbTreeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import struct.map.RBTree;

/**
 * 嵌套结构红黑树控制器
 * 提供HTTP API来测试嵌套结构红黑树的存储和加载功能
 */
@RestController
@RequestMapping("/api/nested-tree")
public class NestedTreeController {

    private static final Logger logger = LoggerFactory.getLogger(NestedTreeController.class);

    private final ReactiveMongoDbTreeRepository treeRepository;
    private final NestedTreeDemo nestedTreeDemo;
    private final NestedRedBlackTreeMongoDbUtils<Integer, String> nestedTreeUtils;

    @Autowired
    public NestedTreeController(
            ReactiveMongoDbTreeRepository treeRepository,
            NestedTreeDemo nestedTreeDemo) {
        this.treeRepository = treeRepository;
        this.nestedTreeDemo = nestedTreeDemo;
        this.nestedTreeUtils = new NestedRedBlackTreeMongoDbUtils<>(Integer.class, String.class, treeRepository);
    }

    /**
     * 运行示例演示
     */
    @GetMapping("/demo/run")
    public ResponseEntity<String> runDemo() {
        try {
            // 在新线程中运行演示，避免阻塞HTTP线程
            new Thread(nestedTreeDemo::runDemo).start();
            return ResponseEntity.ok("演示已开始，请查看日志输出");
        } catch (Exception e) {
            logger.error("启动演示失败", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("启动演示失败: " + e.getMessage());
        }
    }

    /**
     * 保存一个示例树（使用默认数据）
     */
    @PostMapping("/demo/save")
    public Mono<ResponseEntity<String>> saveDemoTree(@RequestParam String treeName) {
        try {
            // 创建工具类
            NestedRedBlackTreeMongoDbUtils<Integer, String> nestedTreeUtils =
                    new NestedRedBlackTreeMongoDbUtils<>(Integer.class, String.class, treeRepository);

            // 创建示例树
            RBTree<Integer, String> demoTree = createDemoTree();

            // 保存树
            return nestedTreeUtils.saveTreeAsNestedStructureToMongoDb(demoTree, treeName)
                    .map(treeId ->
                            ResponseEntity.ok("树已成功保存为嵌套结构，ID: " + treeId)
                    )
                    .onErrorResume(error -> {
                        logger.error("保存树失败", error);
                        return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body("保存树失败: " + error.getMessage()));
                    });
        } catch (Exception e) {
            logger.error("保存示例树失败", e);
            return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("保存示例树失败: " + e.getMessage()));
        }
    }

    /**
     * 查找树信息
     */
    @GetMapping("/find")
    public Mono<ResponseEntity<MongoDbTree>> findTree(@RequestParam String treeIdOrName) {
        return treeRepository.findById(treeIdOrName)
                .switchIfEmpty(treeRepository.findByName(treeIdOrName))
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }

    /**
     * 删除树
     */
    @DeleteMapping("/delete")
    public Mono<ResponseEntity<String>> deleteTree(@RequestParam String treeIdOrName) {
        // 先尝试通过ID查找并删除
        return treeRepository.findById(treeIdOrName)
                .flatMap(tree -> treeRepository.deleteById(tree.getId())
                        .then(Mono.just(ResponseEntity.ok("树已成功删除，ID: " + tree.getId()))))
                // 如果通过ID找不到，尝试通过名称查找并删除
                .switchIfEmpty(treeRepository.findByName(treeIdOrName)
                        .flatMap(tree -> treeRepository.deleteById(tree.getId())
                                .then(Mono.just(ResponseEntity.ok("树已成功删除，名称: " + tree.getName())))))
                // 如果都找不到，返回404
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("未找到指定的树: " + treeIdOrName));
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
     * 获取所有树的列表（只返回基本信息）
     */
    @GetMapping("/list")
    public Mono<ResponseEntity<?>> listTrees() {
        return treeRepository.findAll()
                .collectList()
                .map(trees -> {
                    if (trees.isEmpty()) {
                        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("没有找到任何树");
                    }
                    return ResponseEntity.ok(trees);
                })
                .onErrorResume(error -> {
                    logger.error("获取树列表失败", error);
                    return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body("获取树列表失败: " + error.getMessage()));
                });
    }

    /**
     * 查找包含特定key节点的所有树
     * 注意：此API目前只支持Integer类型的key
     */
    @GetMapping("/find-by-node-key")
    public Mono<ResponseEntity<String>> findTreesByNodeKey(@RequestParam Integer key) {
        try {
            return nestedTreeUtils.findTreesByNodeKey(key)
                    .collectList()
                    .map(trees -> {
                        if (trees.isEmpty()) {
                            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                    .body("未找到包含key为" + key + "的节点的树");
                        }

                        StringBuilder result = new StringBuilder("找到" + trees.size() + "棵包含key为" + key + "的节点的树:\n");
                        for (int i = 0; i < trees.size(); i++) {
                            RBTree<Integer, String> tree = trees.get(i);
                            // 获取树根节点的键作为树的标识（实际应用中可能需要其他方式）
                            String treeId = tree.size() == 0 ? "空树" : tree.getRoot().getKey().toString();
                            result.append("- 树")
                                    .append(i + 1)
                                    .append(": 根节点键 = ")
                                    .append(treeId)
                                    .append(", 大小 = ")
                                    .append(tree.size())
                                    .append("\n");
                        }

                        return ResponseEntity.ok(result.toString());
                    })
                    .onErrorResume(error -> {
                        logger.error("查找包含特定key节点的树失败", error);
                        return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                .body("查找失败: " + error.getMessage()));
                    });
        } catch (Exception e) {
            logger.error("查找包含特定key节点的树时发生异常", e);
            return Mono.just(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("查找时发生异常: " + e.getMessage()));
        }
    }
}