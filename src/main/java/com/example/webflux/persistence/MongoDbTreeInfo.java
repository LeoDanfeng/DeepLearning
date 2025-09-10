package com.example.webflux.persistence;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "tree_infos")
public class MongoDbTreeInfo {
    @Id
    private String id;
    private String name;
    private int size;
    private String rootNodeId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
