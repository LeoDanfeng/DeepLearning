# Springboot

## 启动流程
1. 创建 SpringApplication 实例
    ```
    设置应用类型（Servlet、Reactive、非 Web）
    加载所有 ApplicationContextInitializer
    加载所有 ApplicationListener
    推断并设置主类（Main Application Class）
    ```
2. 执行 run() 方法（核心流程）
   ```
   启动监听器 ApplicationStartingEvent
   环境准备 ApplicationEnvironmentPreparedEvent
   上下文创建 ApplicationContextInitializedEvent
   Bean加载 ApplicationPreparedEvent
   上下文刷新 ApplicationStartedEvent
   Runner执行 
   启动完成 ApplicationReadyEvent
   ```
   
## 自动配置
1. META-INF/spring.factories(META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports) 加载自动配置类
2. @configuration/@AutoConfiguration + @Conditional 自动注入BEAN

## 事件机制
1. SpringApplicationRunListener 负责在不同阶段发布不同的事件
2. ApplicationEventMulticaster 负责将事件广播给所有注册的监听器
3. 使用EventPublisher和@EventListener来完成异步回调处理