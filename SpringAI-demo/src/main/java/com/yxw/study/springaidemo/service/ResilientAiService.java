package com.yxw.study.springaidemo.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 带熔断保护的 AI 服务示例
 */
@Slf4j
@Service
public class ResilientAiService {

    /**
     * 使用熔断器保护的方法
     * @param input 输入参数
     * @return 处理结果
     */
    @CircuitBreaker(name = "aiService", fallbackMethod = "fallbackMethod")
    public String callAiService(String input) {
        log.info("调用 AI 服务，输入: {}", input);
        // 这里放置实际的 AI 服务调用逻辑
        // 例如：return chatClient.call(input);
        return "AI 服务响应: " + input;
    }

    /**
     * 熔断降级方法
     * @param input 输入参数
     * @param throwable 异常信息
     * @return 降级响应
     */
    private String fallbackMethod(String input, Throwable throwable) {
        log.warn("AI 服务熔断降级，原因: {}", throwable.getMessage());
        return "服务暂时不可用，请稍后重试";
    }
}
