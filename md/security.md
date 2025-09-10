# spring-security 认证和授权

## 核心组件

1. SecurityFilterChain
2. UserDetailsService
3. PasswordEncoder
4. AuthenticationManager
5. AuthenticationProvider

## 相关注解

1. @EnableWebSecurity
2. @EnableMethodSecurity
3. @PreAuthorize

## 常见配置项

1. csrf().disable()
2. formLogin().disable()
3. httpBasic().disable()
4. sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
5. authorizeHttpRequests()

## 结合JWT

1. 登录过后颁发一个TOKEN
2. 定义TokenFilter继承OncePerRequestFilter解析token
3. http.addFilterBefore(tokenFilter, UsernamePasswordAuthenticationFilter.class)

## 跨域支持

1. @Bean注入CorsConfigurationSource Bean
    1. @Bean 添加CorsConfigurationSource Bean
    2. 配置Header,Method,Origin,Credentials的跨域配置
2. @Bean注入CorsFilter Bean

## spring-security 过滤器链
```
Security filter chain: [
DisableEncodeUrlFilter
WebAsyncManagerIntegrationFilter
SecurityContextPersistenceFilter
HeaderWriterFilter
CsrfFilter
LogoutFilter
UsernamePasswordAuthenticationFilter
DefaultLoginPageGeneratingFilter
DefaultLogoutPageGeneratingFilter
BasicAuthenticationFilter
RequestCacheAwareFilter
SecurityContextHolderAwareRequestFilter
AnonymousAuthenticationFilter
SessionManagementFilter
ExceptionTranslationFilter
FilterSecurityInterceptor
]
```
1. SecurityContextPersistenceFilter // SecurityContext持久化
2. UsernamePasswordAuthenticationFilter, BasicAuthenticationFilter // 认证
3. FilterSecurityInterceptor/AuthorizationFilter // 授权
4. SessionManagementFilter // 会话管理