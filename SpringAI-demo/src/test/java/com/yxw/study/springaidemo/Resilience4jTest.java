package com.yxw.study.springaidemo;

import com.yxw.study.springaidemo.service.ResilientAiService;
import io.github.resilience4j.circuitbreaker.CircuitBreaker;
import io.github.resilience4j.circuitbreaker.CircuitBreakerRegistry;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Resilience4j 熔断器测试
 */
@Slf4j
@SpringBootTest
public class Resilience4jTest {

    @Autowired
    private ResilientAiService resilientAiService;

    @Autowired
    private CircuitBreakerRegistry circuitBreakerRegistry;

    /**
     * 测试正常调用
     */
    @Test
    public void testNormalCall() {
        log.info("========== 测试正常调用 ==========");
        String result = resilientAiService.callAiService("测试输入");
        log.info("调用结果: {}", result);
        assertNotNull(result);
        assertTrue(result.contains("AI 服务响应"));
    }

    /**
     * 测试熔断器状态
     */
    @Test
    public void testCircuitBreakerState() {
        log.info("========== 测试熔断器状态 ==========");
        CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("aiService");
        
        log.info("熔断器名称: {}", circuitBreaker.getName());
        log.info("熔断器状态: {}", circuitBreaker.getState());
        log.info("熔断器指标: {}", circuitBreaker.getMetrics());
        
        assertEquals(CircuitBreaker.State.CLOSED, circuitBreaker.getState());
    }

    /**
     * 测试多次调用观察熔断器指标
     */
    @Test
    public void testMultipleCalls() {
        log.info("========== 测试多次调用 ==========");
        CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("aiService");
        
        // 执行 10 次调用
        for (int i = 1; i <= 10; i++) {
            try {
                String result = resilientAiService.callAiService("测试 " + i);
                log.info("第 {} 次调用成功: {}", i, result);
            } catch (Exception e) {
                log.error("第 {} 次调用失败: {}", i, e.getMessage());
            }
            
            // 打印当前指标
            log.info("当前状态: {}, 失败率: {}%, 调用次数: {}", 
                    circuitBreaker.getState(),
                    circuitBreaker.getMetrics().getFailureRate(),
                    circuitBreaker.getMetrics().getNumberOfSuccessfulCalls() + 
                    circuitBreaker.getMetrics().getNumberOfFailedCalls());
        }
        
        // 验证熔断器仍然是关闭状态（因为没有失败）
        assertEquals(CircuitBreaker.State.CLOSED, circuitBreaker.getState());
    }

    /**
     * 测试熔断器配置
     */
    @Test
    public void testCircuitBreakerConfig() {
        log.info("========== 测试熔断器配置 ==========");
        CircuitBreaker circuitBreaker = circuitBreakerRegistry.circuitBreaker("aiService");
        
        var config = circuitBreaker.getCircuitBreakerConfig();
        
        log.info("滑动窗口大小: {}", config.getSlidingWindowSize());
        log.info("失败率阈值: {}%", config.getFailureRateThreshold());
        log.info("最小调用次数: {}", config.getMinimumNumberOfCalls());
        log.info("等待时间(秒): {}", config.getWaitIntervalFunctionInOpenState().apply(1));
        log.info("半开状态允许调用数: {}", config.getPermittedNumberOfCallsInHalfOpenState());
        
        assertEquals(10, config.getSlidingWindowSize());
        assertEquals(60.0f, config.getFailureRateThreshold());
    }
}
