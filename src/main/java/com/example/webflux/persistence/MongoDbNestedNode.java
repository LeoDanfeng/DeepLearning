package com.example.webflux.persistence;

import java.util.Objects;

/**
 * 嵌套结构红黑树节点类
 * 用于在MongoDbTree中以嵌套方式表示红黑树的节点
 */
public class MongoDbNestedNode {

    private String key;
    private String value;
    private boolean color;
    private MongoDbNestedNode leftChild;
    private MongoDbNestedNode rightChild;

    // 默认构造函数（MongoDB需要）
    public MongoDbNestedNode() {
    }

    // 带参数的构造函数
    public MongoDbNestedNode(String key, String value, boolean color) {
        this.key = key;
        this.value = value;
        this.color = color;
    }

    // Getters and Setters
    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public boolean isColor() {
        return color;
    }

    public void setColor(boolean color) {
        this.color = color;
    }

    public MongoDbNestedNode getLeftChild() {
        return leftChild;
    }

    public void setLeftChild(MongoDbNestedNode leftChild) {
        this.leftChild = leftChild;
    }

    public MongoDbNestedNode getRightChild() {
        return rightChild;
    }

    public void setRightChild(MongoDbNestedNode rightChild) {
        this.rightChild = rightChild;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MongoDbNestedNode that = (MongoDbNestedNode) o;
        return color == that.color &&
                Objects.equals(key, that.key) &&
                Objects.equals(value, that.value);
        // 注意：这里不比较子节点，避免递归调用导致栈溢出
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value, color);
    }

    @Override
    public String toString() {
        return "MongoDbNestedNode{" +
                "key='" + key + '\'' +
                ", value='" + value + '\'' +
                ", color=" + (color ? "RED" : "BLACK") +
                ", hasLeftChild=" + (leftChild != null) +
                ", hasRightChild=" + (rightChild != null) +
                '}';
    }
}