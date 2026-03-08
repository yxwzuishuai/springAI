package com.yxw.study.springaidemo.config;

import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Resilience4j 熔断器配置类
 */
@Slf4j
@Configuration
public class Resilience4jConfig {

    /**
     * 配置熔断器事件监听
     */
    @Bean
    public CircuitBreakerRegistry circuitBreakerRegistry(CircuitBreakerRegistry registry) {
        registry.circuitBreaker("aiService").getEventPublisher()
                .onStateTransition(event -> log.info("熔断器状态变更: {}", event))
                .onError(event -> log.error("熔断器捕获错误: {}", event))
                .onSuccess(event -> log.debug("熔断器调用成功: {}", event))
                .onCallNotPermitted(event -> log.warn("熔断器拒绝调用: {}", event));
        
        return registry;
    }
}
