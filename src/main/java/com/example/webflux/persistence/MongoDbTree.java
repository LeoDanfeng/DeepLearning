package com.example.webflux.persistence;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

/**
 * 嵌套结构红黑树的MongoDB文档类
 * 用于以嵌套结构存储完整的红黑树
 */
@Document(collection = "nested_trees")
public class MongoDbTree {

    @Id
    private String id;
    private String name;
    private MongoDbNestedNode rootNode;
    private int size;
    private String keyClassName;
    private String valueClassName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // 默认构造函数（MongoDB需要）
    public MongoDbTree() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // 带参数的构造函数
    public MongoDbTree(String name, MongoDbNestedNode rootNode, int size, String keyClassName, String valueClassName) {
        this.name = name;
        this.rootNode = rootNode;
        this.size = size;
        this.keyClassName = keyClassName;
        this.valueClassName = valueClassName;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
        this.updatedAt = LocalDateTime.now();
    }

    public MongoDbNestedNode getRootNode() {
        return rootNode;
    }

    public void setRootNode(MongoDbNestedNode rootNode) {
        this.rootNode = rootNode;
        this.updatedAt = LocalDateTime.now();
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
        this.updatedAt = LocalDateTime.now();
    }

    public String getKeyClassName() {
        return keyClassName;
    }

    public void setKeyClassName(String keyClassName) {
        this.keyClassName = keyClassName;
    }

    public String getValueClassName() {
        return valueClassName;
    }

    public void setValueClassName(String valueClassName) {
        this.valueClassName = valueClassName;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    @Override
    public String toString() {
        return "MongoDbTree{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", size=" + size +
                ", keyClassName='" + keyClassName + '\'' +
                ", valueClassName='" + valueClassName + '\'' +
                '}';
    }
}