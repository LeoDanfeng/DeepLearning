package com.example.webflux.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.data.mongodb.repository.config.EnableReactiveMongoRepositories;

//@Configuration
// 配置传统MongoDB仓库 - 指向非响应式仓库所在包
@EnableMongoRepositories(
    basePackages = "com.example.web.repos",
    repositoryBaseClass = org.springframework.data.mongodb.repository.support.SimpleMongoRepository.class
)
// 配置响应式MongoDB仓库 - 指向响应式仓库所在包
@EnableReactiveMongoRepositories(
    basePackages = "struct.map.persistence",
    repositoryBaseClass = org.springframework.data.mongodb.repository.support.ReactiveMongoRepositoryFactoryBean.class
)
public class MongoConfig {
    // 这里可以添加额外的MongoDB配置（如连接工厂、模板等）
}
