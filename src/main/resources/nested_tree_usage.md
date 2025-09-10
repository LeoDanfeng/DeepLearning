# 嵌套结构红黑树存储和加载功能使用指南

## 功能介绍

本功能提供了一种全新的红黑树存储方式，通过嵌套结构将完整的红黑树作为单个文档存储在MongoDB中，而不是像传统方式那样将树信息和节点分散存储。这种方式使得在MongoDB中可以更直观地查看完整的树结构，便于调试和可视化。

## 创建的文件

为了实现嵌套结构红黑树的存储和加载功能，我们创建了以下文件：

1. `MongoDbTree.java` - 嵌套结构红黑树的MongoDB文档类
2. `MongoDbNestedNode.java` - 嵌套结构红黑树节点类
3. `ReactiveMongoDbTreeRepository.java` - 嵌套结构红黑树的响应式MongoDB仓库接口
4. `NestedRedBlackTreeMongoDbUtils.java` - 专门用于处理嵌套结构的红黑树存储和加载功能的工具类
5. `NestedTreeDemo.java` - 用于演示如何使用嵌套结构红黑树存储和加载功能的示例类
6. `NestedTreeController.java` - 提供HTTP API来测试嵌套结构红黑树的存储和加载功能的控制器类

## 使用方法

### 1. 通过Java代码使用

可以在Java代码中直接使用`NestedRedBlackTreeMongoDbUtils`类来存储和加载嵌套结构的红黑树：

```java
// 创建工具类实例
NestedRedBlackTreeMongoDbUtils<Integer, String> nestedTreeUtils = 
        new NestedRedBlackTreeMongoDbUtils<>(Integer.class, String.class, treeRepository);

// 保存树（假设已有一个EzTreeMap实例tree）
nestedTreeUtils.saveTreeAsNestedStructureToMongoDb(tree, "myNestedTree")
        .subscribe(treeId -> {
            System.out.println("树已成功保存为嵌套结构，ID: " + treeId);
        });

// 加载树
nestedTreeUtils.loadTreeFromNestedStructure("myNestedTree")
        .subscribe(loadedTree -> {
            System.out.println("树已成功加载，大小: " + loadedTree.size());
        });
```

### 2. 通过API测试

我们提供了一组HTTP API，可以通过浏览器或任何HTTP客户端调用：

#### 运行示例演示
```
GET /api/nested-tree/demo/run
```

运行一个完整的演示，包括创建示例树、保存为嵌套结构、从MongoDB加载以及验证结果。结果将输出到应用程序日志中。

#### 保存示例树
```
POST /api/nested-tree/demo/save?treeName=myDemoTree
```

创建一个包含示例数据的红黑树，并将其保存为嵌套结构到MongoDB中。

#### 查找树信息
```
GET /api/nested-tree/find?treeIdOrName=myDemoTree
```

根据树ID或名称查找树信息。

#### 删除树
```
DELETE /api/nested-tree/delete?treeIdOrName=myDemoTree
```

根据树ID或名称删除树。

#### 获取所有树的列表
```
GET /api/nested-tree/list
```

获取MongoDB中所有嵌套结构树的列表。

## 与原方式的区别

### 原方式（RedBlackTreeMongoDbUtils）
- 将树信息和节点分散存储在不同的集合中
- 通过ID关联节点和树
- 优点：节点更新更灵活
- 缺点：不直观，难以直接查看完整树结构

### 嵌套结构方式（NestedRedBlackTreeMongoDbUtils）
- 将完整的树作为单个文档存储
- 使用嵌套结构表示树的层级关系
- 优点：直观，可以在MongoDB中直接查看完整树结构
- 缺点：对于非常大的树，可能会有性能影响

## 查看MongoDB中的嵌套结构树

使用MongoDB Compass或其他MongoDB客户端连接到数据库，可以在`nested_trees`集合中看到以嵌套结构存储的红黑树。文档结构大致如下：

```json
{
  "_id": "64abcdef1234567890abcdef",
  "name": "myNestedTree",
  "size": 7,
  "keyClassName": "java.lang.Integer",
  "valueClassName": "java.lang.String",
  "createdAt": ISODate("2023-06-01T10:00:00Z"),
  "updatedAt": ISODate("2023-06-01T10:00:00Z"),
  "rootNode": {
    "key": "10",
    "value": "Value-10",
    "color": false,
    "leftChild": {
      "key": "5",
      "value": "Value-5",
      "color": true,
      "leftChild": {"key": "3", "value": "Value-3", "color": false}, 
      "rightChild": {"key": "7", "value": "Value-7", "color": false}
    },
    "rightChild": {
      "key": "15",
      "value": "Value-15",
      "color": true,
      "leftChild": {"key": "13", "value": "Value-13", "color": false}, 
      "rightChild": {"key": "18", "value": "Value-18", "color": false}
    }
  }
}
```

这样的结构可以直观地展示整个红黑树的层级关系，便于理解和调试。

## 注意事项

1. 嵌套结构方式适用于中等大小的树，对于非常大的树，可能会有性能影响。
2. 嵌套结构存储和传统分散存储是两种独立的方式，它们之间不会相互干扰。
3. 在MongoDB中，嵌套结构存储在`nested_trees`集合，而传统方式存储在`tree_info`和`tree_nodes`集合中。
4. 使用时，请确保注入的是`ReactiveMongoDbTreeRepository`，而不是传统的树信息和节点仓库。