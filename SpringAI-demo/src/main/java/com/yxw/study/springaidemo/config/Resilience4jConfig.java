package com.yxw.study.springaidemo.config;

import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

/**
 * Resilience4j 熔断器配置类
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
public class Resilience4jConfig {

    private final CircuitBreakerRegistry circuitBreakerRegistry;

    /**
     * 配置熔断器事件监听
     */
    @PostConstruct
    public void init() {
        circuitBreakerRegistry.circuitBreaker("aiService").getEventPublisher()
                .onStateTransition(event -> log.info("熔断器状态变更: {}", event))
                .onError(event -> log.error("熔断器捕获错误: {}", event))
                .onSuccess(event -> log.debug("熔断器调用成功: {}", event))
                .onCallNotPermitted(event -> log.warn("熔断器拒绝调用: {}", event));
        
        log.info("Resilience4j 熔断器事件监听已配置");
    }
}
