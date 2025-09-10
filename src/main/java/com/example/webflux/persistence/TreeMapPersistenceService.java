package com.example.webflux.persistence;

import org.springframework.boot.CommandLineRunner;
import struct.map.RBTree;
import com.example.webflux.repos.ReactiveMongoDbTreeNodeRepository;
import com.example.webflux.repos.ReactiveMongoDbTreeInfoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class TreeMapPersistenceService {
    private final ReactiveMongoDbTreeNodeRepository nodeRepository;
    private final ReactiveMongoDbTreeInfoRepository treeInfoRepository;

    // 保存红黑树到MongoDB
    public <K extends Comparable<K>, V> Mono<String> saveTree(RBTree<K, V> tree, String treeName) {
        RedBlackTreeMongoDbUtils<K, V> utils = new RedBlackTreeMongoDbUtils<>(nodeRepository, treeInfoRepository);
        return utils.saveTreeToMongoDb(tree, treeName);
    }

    // 从MongoDB加载红黑树
    public <K extends Comparable<K>, V> Mono<RBTree<K, V>> loadTree(String treeId, Class<K> keyClass, Class<V> valueClass) {
        RedBlackTreeMongoDbUtils<K, V> utils = new RedBlackTreeMongoDbUtils<>(nodeRepository, treeInfoRepository);
        return utils.loadTreeFromMongoDb(treeId, keyClass, valueClass);
    }

//    @Component
    public static class RunTest implements CommandLineRunner {

        private final ReactiveMongoDbTreeNodeRepository nodeRepository;
        private final ReactiveMongoDbTreeInfoRepository treeInfoRepository;
        private final TreeMapPersistenceService treeMapPersistenceService;

        public RunTest(TreeMapPersistenceService treeMapPersistenceService) {
            this.treeMapPersistenceService = treeMapPersistenceService;
            this.nodeRepository = treeMapPersistenceService.nodeRepository;
            this.treeInfoRepository = treeMapPersistenceService.treeInfoRepository;
        }

        @Override
        public void run(String... args) throws Exception {
            RBTree<Integer, Integer> map = new RBTree<>();
            for (int i = 0; i < 1000; i++) {
                map.put(i, i);
            }
            String treeName = "test-0904-002";
            treeInfoRepository.findByName(treeName)
                    .flatMap(tree -> treeMapPersistenceService.loadTree(tree.getId(), Integer.class, Integer.class))
                    .doOnSuccess((treeMap) -> {
                        System.out.println(treeMap.toDetailedString());
                        System.out.println(map.toDetailedString());
                        System.out.println(treeMap.equals(map));
                    }).subscribe();
        }
    }
}
