package com.example.webflux.persistence;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "tree_nodes")
public class MongoDbTreeNode {
    @Id
    private String id;
    private String treeId;
    private String key;
    private String value;
    private boolean color;
    private String parentId;
    private String leftChildId;
    private String rightChildId;
}
